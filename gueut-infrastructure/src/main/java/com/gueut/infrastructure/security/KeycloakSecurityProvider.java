package com.gueut.infrastructure.security;

import com.gueut.application.ports.out.SecurityProvider;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

/**
 * Implémentation du port SecurityProvider avec Keycloak
 * Cette implémentation est basique et sera étendue dans le module boot
 */
@Component
public class KeycloakSecurityProvider implements SecurityProvider {

    @Override
    public String getCurrentTenantId() {
        // Récupérer depuis les attributs du principal
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof java.util.Map) {
            java.util.Map<String, Object> claims = (java.util.Map<String, Object>) principal;
            Object orgId = claims.get("org_id");
            if (orgId != null) {
                return orgId.toString();
            }
        }
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

    @Override
    public String getCurrentUserId() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

    @Override
    public String getCurrentUserEmail() {
        // À implémenter en récupérant l'email des claims JWT
        return "user@example.com";
    }

    @Override
    public boolean hasRole(String role) {
        return SecurityContextHolder.getContext().getAuthentication()
                .getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(auth -> auth.equals("ROLE_" + role));
    }

    @Override
    public String[] getUserRoles() {
        return SecurityContextHolder.getContext().getAuthentication()
                .getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .map(auth -> auth.replace("ROLE_", ""))
                .toArray(String[]::new);
    }

    @Override
    public String createKeycloakUser(String email, String firstName, String lastName, String password) {
        // À implémenter avec le client Keycloak Admin API
        throw new UnsupportedOperationException("Not yet implemented");
    }

    @Override
    public void assignRoleToUser(String userId, String roleName) {
        // À implémenter avec le client Keycloak Admin API
        throw new UnsupportedOperationException("Not yet implemented");
    }
}
