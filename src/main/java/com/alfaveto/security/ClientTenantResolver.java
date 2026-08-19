package com.alfaveto.security;

import io.quarkus.hibernate.orm.runtime.tenant.TenantResolver;
import io.quarkus.hibernate.orm.PersistenceUnitExtension;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.jwt.JsonWebToken;

@PersistenceUnitExtension
@RequestScoped
public class ClientTenantResolver implements TenantResolver {

    @Inject
    JsonWebToken jwt;

    @Override
    public String getDefaultTenantId() {
        return "default-shop";
    }

    @Override
    public String resolveTenantId() {
        try {
            // If no token or raw token is present, use default
            if (jwt == null || jwt.getRawToken() == null) {
                return getDefaultTenantId();
            }

            String shopId = jwt.getClaim("shop_id");
            if (shopId == null || shopId.isBlank()) {
                return getDefaultTenantId();
            }

            return shopId;
        } catch (Exception e) {
            // Fallback to default tenant if token validation fails during login
            return getDefaultTenantId();
        }
    }
}