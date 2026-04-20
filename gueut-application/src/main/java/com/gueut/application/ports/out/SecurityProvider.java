package com.gueut.application.ports.out;

/**
 * Port de sortie : Sécurité et authentification Keycloak
 * Implémenté par la couche infrastructure
 */
public interface SecurityProvider {
    /**
     * Récupère l'ID du tenant depuis le contexte de sécurité courant
     */
    String getCurrentTenantId();

    /**
     * Récupère l'ID de l'utilisateur Keycloak depuis le contexte courant
     */
    String getCurrentUserId();

    /**
     * Récupère l'email de l'utilisateur courant
     */
    String getCurrentUserEmail();

    /**
     * Vérifie si l'utilisateur a un rôle particulier
     */
    boolean hasRole(String role);

    /**
     * Récupère les rôles de l'utilisateur courant
     */
    String[] getUserRoles();

    /**
     * Crée un nouvel utilisateur dans Keycloak
     */
    String createKeycloakUser(String email, String firstName, String lastName, String password);

    /**
     * Assigne un rôle à un utilisateur
     */
    void assignRoleToUser(String userId, String roleName);
}
