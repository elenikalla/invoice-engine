package com.alfaveto.client;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/")
@RegisterRestClient(configKey = "mydata-api")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface MyDataClient {

    @POST
    @Path("/SendInvoices")
    Response sendInvoices(
            @HeaderParam("aade-user-id") String userId,
            @HeaderParam("Ocp-Apim-Subscription-Key") String subscriptionKey,
            String payloadJson
    );

    @POST
    @Path("/CancelInvoice")
    Response cancelInvoice(
            @HeaderParam("aade-user-id") String userId,
            @HeaderParam("Ocp-Apim-Subscription-Key") String subscriptionKey,
            @QueryParam("invoiceMark") String invoiceMark,
            @QueryParam("cancelMark") String cancelMark
    );

    @GET
    @Path("/requestTransmittedDocs")
    @Produces(MediaType.APPLICATION_XML)
    Response requestDocs(
            @HeaderParam("aade-user-id") String userId,
            @HeaderParam("ocp-apim-subscription-key") String subscriptionKey,
            @QueryParam("dateFrom") String dateFrom,
            @QueryParam("dateTo") String dateTo,
            @QueryParam("mark") Long mark
    );
}

