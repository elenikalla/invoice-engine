package com.alfaveto.service;

import com.alfaveto.model.UserEntity;
import com.alfaveto.model.dto.LoginRequestDto;
import io.smallrye.jwt.build.Jwt;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import org.jboss.logging.Logger;

import java.time.Duration;
import java.util.HashSet;
import java.util.List;

@ApplicationScoped
public class AuthService {

    private static final Logger LOG = Logger.getLogger(AuthService.class);

    public String authenticate(LoginRequestDto request) {
        if (request.username == null || request.password == null) {
            throw new WebApplicationException("Missing credentials", Response.Status.BAD_REQUEST);
        }

        UserEntity user = UserEntity.findByUsername(request.username);

        if (user == null || !user.getPassword().equals(request.password)) {
            LOG.warnf("Failed authentication attempt for username: %s", request.username);
            throw new WebApplicationException("Invalid username or password", Response.Status.UNAUTHORIZED);
        }

        LOG.infof("User authenticated successfully: %s (Shop ID: %s)", user.getUsername(), user.getShopId());

        // Generate JWT token carrying the shop_id claim for tenant isolation
        return Jwt.issuer("https://auth.alfaveto.com")
                .upn(user.getUsername())
                .groups(new HashSet<>(List.of(user.getRole())))
                .claim("shop_id", user.getShopId())
                .expiresIn(Duration.ofHours(8))
                .sign();
    }
}