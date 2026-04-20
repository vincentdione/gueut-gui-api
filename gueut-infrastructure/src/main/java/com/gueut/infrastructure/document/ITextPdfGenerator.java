package com.gueut.infrastructure.document;

import com.gueut.application.ports.out.AnimalRepository;
import com.gueut.application.ports.out.PdfGenerator;
import com.gueut.domain.livestock.aggregate.Animal;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;

/**
 * Implémentation du port PdfGenerator avec OpenPDF
 */
@Component
public class ITextPdfGenerator implements PdfGenerator {
    private final AnimalRepository animalRepository;
    private final AnimalPdfTemplates pdfTemplates;

    public ITextPdfGenerator(AnimalRepository animalRepository, AnimalPdfTemplates pdfTemplates) {
        this.animalRepository = animalRepository;
        this.pdfTemplates = pdfTemplates;
    }

    @Override
    public byte[] generateAnimalCertificate(String animalId, String tenantId) {
        Animal animal = animalRepository.findById(animalId, tenantId)
                .orElseThrow(() -> new IllegalArgumentException("Animal not found"));

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try {
            Document document = new Document();
            PdfWriter.getInstance(document, baos);
            document.open();

            Paragraph title = new Paragraph("CERTIFICAT DE NAISSANCE");
            title.setAlignment(Element.ALIGN_CENTER);
            title.setSpacingAfter(20);
            document.add(title);

            document.add(new Paragraph("Animal: " + animal.getName()));
            document.add(new Paragraph("Race: " + animal.getBreed()));
            document.add(new Paragraph("Type: " + animal.getType().getValue()));
            document.add(new Paragraph("Sexe: " + animal.getGender().getValue()));
            document.add(new Paragraph("Date de naissance: " + animal.getBirthDate()));
            document.add(new Paragraph("Couleur: " + animal.getColor()));

            document.close();
        } catch (DocumentException e) {
            throw new RuntimeException("Error generating PDF", e);
        }
        return baos.toByteArray();
    }

    @Override
    public byte[] generateAnimalSheet(String animalId, String tenantId) {
        Animal animal = animalRepository.findById(animalId, tenantId)
                .orElseThrow(() -> new IllegalArgumentException("Animal not found"));

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try {
            Document document = new Document();
            PdfWriter.getInstance(document, baos);
            document.open();

            Paragraph title = new Paragraph("FICHE ANIMAL");
            title.setAlignment(Element.ALIGN_CENTER);
            title.setSpacingAfter(20);
            document.add(title);

            document.add(new Paragraph("ID: " + animal.getId()));
            document.add(new Paragraph("Nom: " + animal.getName()));
            document.add(new Paragraph("Race: " + animal.getBreed()));
            document.add(new Paragraph("Type: " + animal.getType().getValue()));
            document.add(new Paragraph("Sexe: " + animal.getGender().getValue()));
            document.add(new Paragraph("Date de naissance: " + animal.getBirthDate()));
            document.add(new Paragraph("Couleur: " + animal.getColor()));
            document.add(new Paragraph("Statut: " + animal.getStatus().getValue()));

            document.close();
        } catch (DocumentException e) {
            throw new RuntimeException("Error generating PDF", e);
        }
        return baos.toByteArray();
    }

    @Override
    public byte[] generatePedigreeReport(String animalId, String tenantId) {
        Animal animal = animalRepository.findById(animalId, tenantId)
                .orElseThrow(() -> new IllegalArgumentException("Animal not found"));

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try {
            Document document = new Document();
            PdfWriter.getInstance(document, baos);
            document.open();

            Paragraph title = new Paragraph("RAPPORT GÉNÉALOGIQUE");
            title.setAlignment(Element.ALIGN_CENTER);
            title.setSpacingAfter(20);
            document.add(title);

            document.add(new Paragraph("Animal: " + animal.getName()));
            document.add(new Paragraph(""));

            Paragraph genealogy = new Paragraph("Généalogie:");
            genealogy.getFont().setStyle(Font.BOLD);
            document.add(genealogy);

            if (animal.getPedigree().getFatherId() != null || animal.getPedigree().getMotherId() != null) {
                document.add(new Paragraph("Père: " + (animal.getPedigree().getFatherId() != null ? animal.getPedigree().getFatherId() : "N/A")));
                document.add(new Paragraph("Mère: " + (animal.getPedigree().getMotherId() != null ? animal.getPedigree().getMotherId() : "N/A")));
            } else {
                document.add(new Paragraph("Aucune information généalogique disponible"));
            }

            document.close();
        } catch (DocumentException e) {
            throw new RuntimeException("Error generating PDF", e);
        }
        return baos.toByteArray();
    }
}
