package com.alfaveto.resource;

import com.alfaveto.model.dto.LoginRequestDto;
import com.alfaveto.service.AuthService;
import io.quarkus.logging.Log;
import jakarta.annotation.security.PermitAll;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;


@Path("/api/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@PermitAll
public class AuthResource {

    @Inject
    AuthService authService;

    @POST
    @Path("/login")
    public Response login(LoginRequestDto request) {
        try {
            String token = authService.authenticate(request);
            return Response.ok(new TokenResponse(token)).build();
        } catch (Exception e) {
            Log.error("CRITICAL LOGIN EXCEPTION STACKTRACE:", e);
            throw e;
        }
    }

    public static class TokenResponse {
        public String token;
        public TokenResponse(String token) { this.token = token; }
    }
}