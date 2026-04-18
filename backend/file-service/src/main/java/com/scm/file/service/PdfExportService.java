package com.scm.file.service;

import com.itextpdf.io.font.constants.StandardFonts;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class PdfExportService {

    public byte[] generatePdfFromContacts(List<Map<String, String>> contacts) throws IOException {
        log.info("Generating PDF for {} contacts", contacts.size());

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter writer = new PdfWriter(baos);
        PdfDocument pdfDoc = new PdfDocument(writer);
        Document document = new Document(pdfDoc);

        PdfFont font = PdfFontFactory.createFont(StandardFonts.HELVETICA);
        PdfFont boldFont = PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD);

        document.add(new Paragraph("Contact List").setFont(boldFont).setFontSize(16));

        Table table = new Table(5);
        table.addHeaderCell(new Cell().add(new Paragraph("Name").setFont(boldFont)));
        table.addHeaderCell(new Cell().add(new Paragraph("Email").setFont(boldFont)));
        table.addHeaderCell(new Cell().add(new Paragraph("Phone").setFont(boldFont)));
        table.addHeaderCell(new Cell().add(new Paragraph("Gender").setFont(boldFont)));
        table.addHeaderCell(new Cell().add(new Paragraph("Date of Birth").setFont(boldFont)));

        for (Map<String, String> contact : contacts) {
            table.addCell(new Cell().add(new Paragraph(contact.getOrDefault("name", "-")).setFont(font)));
            table.addCell(new Cell().add(new Paragraph(contact.getOrDefault("email", "-")).setFont(font)));
            table.addCell(new Cell().add(new Paragraph(contact.getOrDefault("phone", "-")).setFont(font)));
            table.addCell(new Cell().add(new Paragraph(contact.getOrDefault("gender", "-")).setFont(font)));
            table.addCell(new Cell().add(new Paragraph(contact.getOrDefault("dob", "-")).setFont(font)));
        }

        document.add(table);
        document.close();

        log.info("PDF generated successfully");
        return baos.toByteArray();
    }
}

