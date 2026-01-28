package com.example.demo.utils.excel;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.example.demo.exception.business.BusinessException;

import java.io.*;
import java.util.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Slf4j
public class ExcelUtils {

    // 1. เขียนไฟล์ใหม่แบบ Dynamic (ใช้ SXSSF สำหรับข้อมูลเยอะ)
    public static <T> ByteArrayInputStream exportDynamic(List<String> topHeaders, List<String> leftHeaders, List<List<T>> data) {

        try (SXSSFWorkbook workbook = new SXSSFWorkbook(100);
            ByteArrayOutputStream out = new ByteArrayOutputStream()) {


            //create path name and folder name maybe input name of file and recheck if file exist or not
            //if exist then create with add number to name of file
            Path path = Paths.get("excelFolder/newFile" , "my_report2.xlsx");
            //check folder exit or not
            try {
                Files.createDirectories(path.getParent());
            } catch (Exception e) {
                log.error("Create folder error", e);
                throw new BusinessException("Create folder failed", "Create folder failed");
            }
            //create sheet name
            Sheet sheet = workbook.createSheet("Data");
            //create start row and start column (check if topHeaders and leftHeaders is not null)
            int startRow = (topHeaders != null && !topHeaders.isEmpty()) ? 1 : 0;
            int startCol = (leftHeaders != null && !leftHeaders.isEmpty()) ? 1 : 0;

            //write top header (if topHeaders is not null and not empty)
            if (topHeaders != null && !topHeaders.isEmpty()) {
                Row row = sheet.createRow(0);
                for (int i = 0; i < topHeaders.size(); i++) {
                    Cell cell = row.createCell(i);
                    cell.setCellValue(topHeaders.get(i));
                }
            }
            //write left header (if leftHeaders is not null and not empty)
            if (leftHeaders != null && !leftHeaders.isEmpty()) {
                for (int i = 0; i < leftHeaders.size(); i++) {
                    Row row = sheet.getRow(i + startRow);
                    if (row == null) row = sheet.createRow(i + startRow);
                    Cell cell = row.getCell(0);
                    if (cell == null) cell = row.createCell(0);
                    cell.setCellValue(leftHeaders.get(i));
                }
            }
            if (data != null) {
                //loop data and write to sheet (row and column)
                for (int i = 0; i < data.size(); i++) {
                    int index_row = i + startRow;
                    Row row = sheet.getRow(index_row);
                    if (row == null) row = sheet.createRow(index_row);
                    List<T> rowData = data.get(i);
                    for (int j = 0; j < rowData.size(); j++) {
                        int index_col = j + startCol;
                        Cell cell = row.getCell(index_col);
                        if (cell == null) cell = row.createCell(index_col);
                        setCellValue(cell, rowData.get(j));
                    }
                }
            }

            workbook.setForceFormulaRecalculation(true);
            //write for return file
            workbook.write(out);
            try (FileOutputStream fos = new FileOutputStream(path.toString())) {
                //write for save file
                workbook.write(fos);
            } catch (IOException e) {
                log.error("Export error", e);
                throw new RuntimeException("Export failed", e);
            }

            return new ByteArrayInputStream(out.toByteArray());
        } catch (IOException e) {
            log.error("Export error", e);
            throw new RuntimeException("Export failed", e);
        }
    }

    // 2. เขียนทับลง Template (ใช้ XSSF)
    public static <T> ByteArrayInputStream writeToTemplate(InputStream templateStream, int startRow, int startCol, List<List<T>> data) {
        try (Workbook workbook = new XSSFWorkbook(templateStream);
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.getSheetAt(0);
            if (data != null) {
                for (int i = 0; i < data.size(); i++) {
                    Row row = sheet.getRow(i + startRow);
                    if (row == null) row = sheet.createRow(i + startRow);

                    List<T> rowData = data.get(i);
                    for (int j = 0; j < rowData.size(); j++) {
                        Cell cell = row.getCell(j + startCol);
                        if (cell == null) cell = row.createCell(j + startCol);
                        setCellValue(cell, rowData.get(j));
                    }
                }
            }

            workbook.setForceFormulaRecalculation(true);
            workbook.write(out);
            return new ByteArrayInputStream(out.toByteArray());
        } catch (IOException e) {
            log.error("Template error", e);
            throw new RuntimeException("Template processing failed", e);
        }
    }

    // 3. อ่านไฟล์ Excel (Read)
    public static List<List<String>> readExcel(InputStream is) {
        List<List<String>> data = new ArrayList<>();
        // workbook จะถูกปิดอัตโนมัติหลังจบ block นี้
        try (Workbook workbook = WorkbookFactory.create(is)) {
            Sheet sheet = workbook.getSheetAt(0);
            DataFormatter formatter = new DataFormatter();

            for (Row row : sheet) {
                List<String> rowData = new ArrayList<>();
                for (int cn = 0; cn < row.getLastCellNum(); cn++) {
                    Cell cell = row.getCell(cn, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                    rowData.add(formatter.formatCellValue(cell));
                }
                data.add(rowData);
            }
        } catch (IOException e) {
            log.error("Read error", e);
        }
        return data;
    }

    private static void setCellValue(Cell cell, Object value) {
        if (value instanceof Number n) cell.setCellValue(n.doubleValue());
        else if (value instanceof Boolean b) cell.setCellValue(b);
        else if (value != null) cell.setCellValue(value.toString());
    }
}