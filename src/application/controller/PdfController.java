package application.controller;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Map;

public class PdfController {
    private EntretienController entretienController = new EntretienController();

    public void generatePdf(int numFacture, String nomClient, String immatriculationVoiture) {
        try {
            Map<String, Long> entretienListe = entretienController.getFacture(numFacture);
            long total = 0;
            for (Long value : entretienListe.values()) {
                total += value;
            }

            LocalDate currentDate = LocalDate.now();
            // Format the date as day-month-year (DMY)
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            String dateFacture = currentDate.format(formatter);

            // Create a new PDF document
            PDDocument document = new PDDocument();

            // Create a new page
            PDPage page = new PDPage();
            document.addPage(page);

            // Create a content stream for writing to the page
            PDPageContentStream contentStream = new PDPageContentStream(document, page);

            // Begin the text block
            contentStream.beginText();

            // Set the font and font size
            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 12);

            // Set the starting position for the text
            float textX = 25;
            float textY = 700;
            float lineSpacing = 15;

            // Write the text to the page
            contentStream.newLineAtOffset(textX, textY);
            contentStream.showText("Date: " + dateFacture);
            contentStream.newLine();
            textY -= lineSpacing;
            contentStream.newLineAtOffset(0, -lineSpacing);
            contentStream.showText("Nom du Client: " + nomClient);
            contentStream.newLine();
            textY -= lineSpacing;
            contentStream.newLineAtOffset(0, -lineSpacing);
            contentStream.showText("Voiture: " + immatriculationVoiture);
            contentStream.newLine();
            textY -= lineSpacing;
            contentStream.newLineAtOffset(0, -lineSpacing);
            contentStream.showText("Service");
            contentStream.newLine();
            textY -= lineSpacing;
            contentStream.newLineAtOffset(100, 0);
            contentStream.showText("Montant");
            contentStream.newLine();
            textY -= lineSpacing;
            contentStream.newLineAtOffset(-100, -lineSpacing);

            for (Map.Entry<String, Long> entry : entretienListe.entrySet()) {
                String key = entry.getKey();
                long value = entry.getValue();
                contentStream.showText(key);
                contentStream.newLine();
                textY -= lineSpacing;
                contentStream.newLineAtOffset(0, -lineSpacing);
                contentStream.showText(String.valueOf(value));
                contentStream.newLine();
                textY -= lineSpacing;
                contentStream.newLineAtOffset(0, -lineSpacing);
            }

            contentStream.showText("Total");
            contentStream.newLine();
            contentStream.showText(String.valueOf(total));
            contentStream.newLine();

            // End the text block
            contentStream.endText();

            // Close the content stream
            contentStream.close();

            // Save the document to a file
            document.save("fact N°" + numFacture);

            // Close the document
            document.close();

            System.out.println("PDF created successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
