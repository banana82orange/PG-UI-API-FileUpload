package com.example.demo.services;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


import org.apache.poi.xssf.streaming.SXSSFWorkbook;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.exception.business.BusinessException;


import com.github.pjfanning.xlsx.StreamingReader;

import org.apache.poi.ss.usermodel.*;
import java.util.*;

import com.example.demo.dto.ExcelResponseDTO;
import com.example.demo.dto.Passenger;
import com.example.demo.dto.PassengerDTO;
@Service
public class excelService {

    public ExcelResponseDTO  processExcel(MultipartFile file , String flightno) {
    ExcelResponseDTO response = new ExcelResponseDTO();
    LocalDate today = LocalDate.now();
    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy").withChronology(java.time.chrono.IsoChronology.INSTANCE);

    try (InputStream is = file.getInputStream();
         Workbook workbook = StreamingReader.builder().rowCacheSize(100).open(is)) {

        Sheet sheet = workbook.getSheetAt(0);
        DataFormatter formatter = new DataFormatter();

        for (Row r : sheet) {
            if (r.getRowNum() == 0) continue;

            List<String> invalidColumns = new ArrayList<>();
            String fName = formatter.formatCellValue(r.getCell(0));
            String lName = formatter.formatCellValue(r.getCell(1));
            String gender = formatter.formatCellValue(r.getCell(2));
            String dob = new SimpleDateFormat("dd/MM/yyyy", Locale.US).format(r.getCell(3).getDateCellValue());
            String nation = formatter.formatCellValue(r.getCell(4));
            System.out.println("row " +  fName +" " + lName +" " + gender +" " + dob +" " + nation + " " + dtf);

            if (fName == null || !fName.matches("^[a-zA-Z]{1,20}$")) invalidColumns.add("First name");
            if (lName == null || !lName.matches("^[a-zA-Z]{1,20}$")) invalidColumns.add("Last name");
            if (!List.of("Male", "Female", "Unknown").contains(gender)) invalidColumns.add("Gender");

            try {
                if (LocalDate.parse(dob, dtf).isAfter(today)){
                        invalidColumns.add("Date of birth");
                }
            } catch (Exception e) { invalidColumns.add("Date of birth"); }

            if (nation == null || !nation.matches("^[A-Z]{3}$")) invalidColumns.add("Nationality");

            if (!invalidColumns.isEmpty()) {
                response.hasError = true;
                String cols = String.join(", ", invalidColumns);
                response.errorMessages.add("Row " + (r.getRowNum() + 1) + " Invalid " + cols);
            }
            Passenger p = new Passenger();
            p.firstName = fName; p.lastName = lName; p.gender = gender;
            p.dob = dob; p.nationality = nation;
            response.data.add(p);
        }
    } catch (Exception e) {

        throw new BusinessException("FILE_ERROR", "อ่านไฟล์ไม่ได้");
    }
    return response;
}

    public ByteArrayInputStream exportPassengersToExcel(List<PassengerDTO> passengers){
        try (SXSSFWorkbook workbook = new SXSSFWorkbook(100);
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            Sheet sheet = workbook.createSheet("Passenger List");
            String[] headers = {"First Name", "Last Name", "Gender", "DOB", "Nationality"};

            CellStyle headerStyle = workbook.createCellStyle();
            Font font = workbook.createFont();
            font.setBold(true);
            headerStyle.setFont(font);

            Row headerRow = sheet.createRow(0);
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                cell.setCellStyle(headerStyle);
            }


            int rowIdx = 1;
            for (PassengerDTO p : passengers) {
                Row row = sheet.createRow(rowIdx++);

                row.createCell(0).setCellValue(p.getFirstName());
                row.createCell(1).setCellValue(p.getLastName());
                row.createCell(2).setCellValue(p.getGender());
                row.createCell(3).setCellValue(p.getDob());
                row.createCell(4).setCellValue(p.getNationality());
            }

            workbook.write(out);
            workbook.dispose();

            return new ByteArrayInputStream(out.toByteArray());

        } catch (Exception e) {
            throw new RuntimeException("Failed to export Excel: " + e.getMessage());
        }
    }
}


