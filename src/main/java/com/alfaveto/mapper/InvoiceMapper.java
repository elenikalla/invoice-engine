package com.alfaveto.mapper;

import com.alfaveto.model.dto.*;
import com.alfaveto.model.CustomerEntity;
import com.alfaveto.model.InvoiceEntity;
import com.alfaveto.model.InvoiceItemEntity;
import org.mapstruct.*;

import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static org.mapstruct.MappingConstants.ComponentModel.JAKARTA_CDI;

@Mapper(componentModel = JAKARTA_CDI,
injectionStrategy = InjectionStrategy.CONSTRUCTOR,
unmappedSourcePolicy = ReportingPolicy.IGNORE,
unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface InvoiceMapper {

    @Mapping(target = "issuer", source = "issuerVatNumber", qualifiedByName = "mapIssuer")
    @Mapping(target = "counterpart", source = "invoice.customer")
    @Mapping(target = "invoiceHeader", source = "invoice")
    @Mapping(target = "invoiceDetails", source = "invoice.items")
    @Mapping(target = "invoiceSummary", source = "invoice")
    InvoicePayloadDto toAadePayload(InvoiceEntity invoice, String issuerVatNumber);

    @Named("mapIssuer")
    default IssuerDto mapIssuer(String issuerVatNumber) {
        IssuerDto issuer = new IssuerDto();
        issuer.setVatNumber(issuerVatNumber);
        issuer.setCountry("GR");
        issuer.setBranch(0);
        return issuer;
    }

    @Mapping(target = "vatNumber", source = "vatNumber")
    @Mapping(target = "country", constant = "GR")
    @Mapping(target = "name", source = "name")
    CounterpartDto mapCounterpart(CustomerEntity customer);

    @Mapping(target = "series", constant = "1")
    @Mapping(target = "aa", source = "invoiceNumber")
    @Mapping(target = "issueDate", source = "issueDate", qualifiedByName = "formatDate")
    @Mapping(target = "invoiceType", constant = "1.1")
    @Mapping(target = "currency", constant = "EUR")
    InvoiceHeaderDto mapHeader(InvoiceEntity invoice);

    @Named("formatDate")
    default String formatDate(OffsetDateTime date) {
        return date != null ? date.format(DateTimeFormatter.ISO_LOCAL_DATE) : null;
    }

    @Mapping(target = "lineNumber", ignore = true) // Can be handled via custom expression or post-processing if needed
    @Mapping(target = "netValue", source = "netValue")
    @Mapping(target = "vatCategory", source = "product.vatCategory")
    @Mapping(target = "vatAmount", source = "vatAmount")
    @Mapping(target = "lineTotal", source = "grossValue")
    InvoiceDetailDto mapItem(InvoiceItemEntity item);

    List<InvoiceDetailDto> mapItems(List<InvoiceItemEntity> items);

    @Mapping(target = "totalNetValue", source = "totalNetValue")
    @Mapping(target = "totalVatAmount", source = "totalVat")
    @Mapping(target = "totalGrossValue", source = "totalGrossValue")
    InvoiceSummaryDto mapSummary(InvoiceEntity invoice);
}