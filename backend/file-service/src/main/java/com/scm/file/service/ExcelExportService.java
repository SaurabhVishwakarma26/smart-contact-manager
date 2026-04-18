package com.scm.file.service;

import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class ExcelExportService {

    public byte[] generateExcelFromContacts(List<Map<String, String>> contacts) throws IOException {
        log.info("Generating Excel for {} contacts", contacts.size());

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Contacts");

        CellStyle headerStyle = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBold(true);
        headerStyle.setFont(font);

        Row headerRow = sheet.createRow(0);
        String[] headers = {"Name", "Email", "Phone", "Gender", "Date of Birth", "LinkedIn", "Instagram"};

        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }

        int rowNum = 1;
        for (Map<String, String> contact : contacts) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(contact.getOrDefault("name", ""));
            row.createCell(1).setCellValue(contact.getOrDefault("email", ""));
            row.createCell(2).setCellValue(contact.getOrDefault("phone", ""));
            row.createCell(3).setCellValue(contact.getOrDefault("gender", ""));
            row.createCell(4).setCellValue(contact.getOrDefault("dob", ""));
            row.createCell(5).setCellValue(contact.getOrDefault("linkedin", ""));
            row.createCell(6).setCellValue(contact.getOrDefault("instagram", ""));
        }

        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        workbook.write(baos);
        workbook.close();

        log.info("Excel generated successfully");
        return baos.toByteArray();
    }
}

