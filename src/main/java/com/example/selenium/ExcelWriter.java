package com.example.selenium;

import org.apache.poi.xssf.usermodel.*;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

public class ExcelWriter {

    public void write(List<Offer> offers) {

        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet("Car Offers");

        // Header
        XSSFRow header = sheet.createRow(0);
        header.createCell(0).setCellValue("Car Name");
        header.createCell(1).setCellValue("Offer Description");

        // Data rows
        int rowIndex = 1;
        for (Offer o : offers) {
            XSSFRow row = sheet.createRow(rowIndex++);
            row.createCell(0).setCellValue(o.getCarName());
            row.createCell(1).setCellValue(o.getDescription());
        }

        // Auto size
        sheet.autoSizeColumn(0);
        sheet.autoSizeColumn(1);

        // Timestamp filename
        String fileName = "offers_" + System.currentTimeMillis() + ".xlsx";

        try (FileOutputStream fileOut = new FileOutputStream(fileName)) {
            workbook.write(fileOut);
            System.out.println("Excel created: " + fileName);
        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            workbook.close();
        } catch (IOException ignored) {}
    }
}
