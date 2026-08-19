package com.alfaveto.service;

import com.alfaveto.client.MyDataClient;
import com.alfaveto.mapper.InvoiceMapper;
import com.alfaveto.model.dto.*;
import com.alfaveto.model.InvoiceEntity;
import com.alfaveto.model.InvoiceItemEntity;
import com.alfaveto.model.MyDataTransmissionLogEntity;
import com.alfaveto.repository.InvoiceRepository;
import com.alfaveto.repository.MyDataTransmissionLogRepository;
import com.alfaveto.util.QrUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.vertx.ext.web.handler.sockjs.impl.StringEscapeUtils;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@ApplicationScoped
public class InvoiceService {

    @Inject
    InvoiceRepository invoiceRepository;

    @Inject
    MyDataTransmissionLogRepository transmissionLogRepository;

    @Inject
    @RestClient
    MyDataClient myDataClient;

    @Inject
    ObjectMapper objectMapper;

    @Inject
    InvoiceMapper invoiceMapper;

    @ConfigProperty(name = "aade.user.id", defaultValue = "test_user")
    String aadeUserId;

    @ConfigProperty(name = "aade.subscription.key", defaultValue = "test_key")
    String aadeSubscriptionKey;

    @ConfigProperty(name = "issuer.vat.number", defaultValue = "000000000")
    String issuerVatNumber;
    @Inject
    QrUtil qrUtil;

    public byte[] getInvoiceQrCode(Long invoiceId) {
        MyDataTransmissionLogEntity log = transmissionLogRepository
                .find("invoice.id = ?1 and status = 'SUCCESS'", invoiceId).firstResult();

        if (log == null) {
            throw new IllegalStateException("No valid MARK found for this invoice.");
        }

        String qrUrl = "https://mydata.aade.gr/portal/app/index.html?q=" +
                issuerVatNumber + "_" + log.getMyDataMark() + "_" + log.getInvoice().getTotalGrossValue();

        return qrUtil.generateQrCodeImage(qrUrl, 250, 250);
    }

    @Transactional
    public InvoiceEntity transmitInvoice(Long invoiceId) {
        InvoiceEntity invoice = invoiceRepository.findById(invoiceId);
        if (invoice == null) {
            throw new IllegalArgumentException("Invoice not found with ID: " + invoiceId);
        }

        // 1. Map internal entity to AADE DTO payload
        InvoicePayloadDto payload = invoiceMapper.toAadePayload(invoice, issuerVatNumber);
        String payloadJson;
        try {
            payloadJson = objectMapper.writeValueAsString(payload);
        } catch (Exception e) {
            throw new RuntimeException("Failed to serialize invoice payload for myDATA", e);
        }

        // 2. Transmit to AADE API via MicroProfile Rest Client
        Response response = null;
        String responseBody = null;
        boolean isSuccess = false;
        String mark = null;
        String uid = null;

        try {
            response = myDataClient.sendInvoices(aadeUserId, aadeSubscriptionKey, payloadJson);
            responseBody = response.readEntity(String.class);
            isSuccess = (response.getStatus() >= 200 && response.getStatus() < 300);

            // In a production app, you would parse the MARK from the AADE XML/JSON response body here
            // mark = extractMarkFromResponse(responseBody);

        } catch (Exception e) {
            responseBody = "Exception during transmission: " + e.getMessage();
            isSuccess = false;
        } finally {
            if (response != null) {
                response.close();
            }
        }

        // 3. Log the transmission attempt
        MyDataTransmissionLogEntity log = new MyDataTransmissionLogEntity();
        log.setInvoice(invoice);
        log.setRequestPayload(payloadJson);
        log.setResponsePayload(responseBody);
        log.setMyDataMark(mark);
        log.setMyDataUid(uid);
        log.setStatus(isSuccess ? "SUCCESS" : "FAILED");
        transmissionLogRepository.persist(log);

        // 4. Update invoice status if transmission succeeded
        if (isSuccess) {
            invoice.setStatus("TRANSMITTED");
            invoiceRepository.persist(invoice);
        }

        return invoice;
    }
    @Transactional
    public void cancelInvoice(Long invoiceId) {
        InvoiceEntity invoice = invoiceRepository.findById(invoiceId);

        // Retrieve the MARK of the original successful transmission
        MyDataTransmissionLogEntity originalLog = transmissionLogRepository
                .find("invoice.id = ?1 and status = 'SUCCESS'", invoiceId).firstResult();

        if (originalLog == null || originalLog.getMyDataMark() == null) {
            throw new IllegalStateException("Cannot cancel an invoice without a valid MARK.");
        }

        // Call the AADE Cancellation endpoint
        Response response = myDataClient.cancelInvoice(aadeUserId, aadeSubscriptionKey, originalLog.getMyDataMark(), null);

        if (response.getStatus() == 200) {
            invoice.setStatus("CANCELLED");

            // Log the cancellation
            MyDataTransmissionLogEntity cancelLog = new MyDataTransmissionLogEntity();
            cancelLog.setInvoice(invoice);
            cancelLog.setStatus("CANCELLED");
            cancelLog.setResponsePayload(response.readEntity(String.class));
            transmissionLogRepository.persist(cancelLog);
        } else {
            throw new RuntimeException("Cancellation failed: " + response.readEntity(String.class));
        }
    }

    public String getAllInvoices() {
        String dateFrom = "01/01/2026";
        String dateTo = "31/12/2026";
        Long startingMark = 0L;

        Response response = null;
        try {
            response = myDataClient.requestDocs(aadeUserId, aadeSubscriptionKey, dateFrom, dateTo, startingMark);
            String rawBody = response.readEntity(String.class);

            if (response.getStatus() >= 200 && response.getStatus() < 300) {
                // 1. Remove the Microsoft wrapper tags if present
                String cleaned = rawBody.replaceAll("(?s)<string[^>]*>(.*?)</string>", "$1");

                // 2. Unescape common HTML/XML entities
                cleaned = cleaned.replace("&lt;", "<")
                        .replace("&gt;", ">")
                        .replace("&amp;", "&")
                        .replace("&quot;", "\"")
                        .replace("&apos;", "'");

                return cleaned;
            } else {
                throw new RuntimeException("AADE API error: " + rawBody);
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch invoices from AADE", e);
        } finally {
            if (response != null) {
                response.close();
            }
        }
    }

}