package com.alfaveto.resource;

import com.alfaveto.service.InvoiceService;
import io.quarkus.security.Authenticated;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.HashMap;
import java.util.Map;

@Path("/api/invoices")
@Authenticated
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class InvoiceResource {

    @Inject
    InvoiceService invoiceService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getInvoicesForFrontend() {
        try {
            String xmlData = invoiceService.getAllInvoices();

            // Wrap the XML or parsed data in a simple JSON-friendly record/map
            Map<String, Object> payload = new HashMap<>();
            payload.put("status", "success");
            payload.put("data", xmlData);

            return Response.ok(payload).build();
        } catch (Exception e) {
            Map<String, Object> errorPayload = new HashMap<>();
            errorPayload.put("status", "error");
            errorPayload.put("message", e.getMessage());
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity(errorPayload).build();
        }
    }

    @POST
    @Path("/{id}/transmit")
    public Response transmit(@PathParam("id") Long id) {
        return Response.ok(invoiceService.transmitInvoice(id)).build();
    }

    @POST
    @Path("/{id}/cancel")
    public Response cancel(@PathParam("id") Long id) {
        invoiceService.cancelInvoice(id);
        return Response.noContent().build();
    }

    @GET
    @Path("/{id}/qr")
    @Produces("image/png")
    public byte[] getQr(@PathParam("id") Long id) {
        return invoiceService.getInvoiceQrCode(id);
    }
}