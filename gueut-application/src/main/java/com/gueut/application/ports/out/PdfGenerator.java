package com.gueut.application.ports.out;

/**
 * Port de sortie : Génération de PDF
 * Implémenté par la couche infrastructure
 */
public interface PdfGenerator {
    byte[] generateAnimalCertificate(String animalId, String tenantId);

    byte[] generateAnimalSheet(String animalId, String tenantId);

    byte[] generatePedigreeReport(String animalId, String tenantId);
}
