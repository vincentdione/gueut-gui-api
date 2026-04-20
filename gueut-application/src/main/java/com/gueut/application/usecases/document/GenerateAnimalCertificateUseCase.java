package com.gueut.application.usecases.document;

import com.gueut.application.ports.out.AnimalRepository;
import com.gueut.application.ports.out.PdfGenerator;
import com.gueut.application.ports.out.SecurityProvider;
import com.gueut.domain.livestock.aggregate.Animal;

/**
 * Cas d'usage : Générer un certificat de naissance
 */
public class GenerateAnimalCertificateUseCase {
    private final AnimalRepository animalRepository;
    private final PdfGenerator pdfGenerator;
    private final SecurityProvider securityProvider;

    public GenerateAnimalCertificateUseCase(
            AnimalRepository animalRepository,
            PdfGenerator pdfGenerator,
            SecurityProvider securityProvider
    ) {
        this.animalRepository = animalRepository;
        this.pdfGenerator = pdfGenerator;
        this.securityProvider = securityProvider;
    }

    public byte[] execute(String animalId) {
        String tenantId = securityProvider.getCurrentTenantId();

        // Vérifier que l'animal existe
        Animal animal = animalRepository.findById(animalId, tenantId)
                .orElseThrow(() -> new IllegalArgumentException("Animal not found"));

        // Générer le PDF
        return pdfGenerator.generateAnimalCertificate(animalId, tenantId);
    }
}
