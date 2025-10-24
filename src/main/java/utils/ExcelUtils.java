package utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import base.BaseTest;

public class ExcelUtils {
	protected static final Logger logger = LogManager.getLogger(ExcelUtils.class);
    private Workbook workbook;
    private String filePath;

    public ExcelUtils(String excelFilePath) {
        this.filePath = System.getProperty("user.dir") + File.separator + excelFilePath;
        loadExcelFile();
    }

    private void loadExcelFile() {
        try (FileInputStream fis = new FileInputStream(new File(filePath))) {
            workbook = new XSSFWorkbook(fis);
            logger.info("Successfully loaded Excel file: " + filePath);
        } catch (IOException e) {
            logger.error("Error loading Excel file: " + filePath, e);
            throw new RuntimeException("Failed to load Excel file: " + filePath, e);
        }
    }

    public String getCellData(String sheetName, int rowNum, int colNum) {
        try {
            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                logger.warn("Sheet not found: " + sheetName);
                return null;
            }

            Row row = sheet.getRow(rowNum);
            if (row == null) {
                logger.warn("Row not found: " + rowNum);
                return null;
            }

            Cell cell = row.getCell(colNum);
            if (cell == null) {
                logger.warn("Cell not found at row: " + rowNum + ", col: " + colNum);
                return null;
            }

            return getCellValue(cell);
        } catch (Exception e) {
            logger.error("Error retrieving cell data from sheet: " + sheetName + ", row: " + rowNum + ", col: " + colNum, e);
            return null;
        }
    }

    private String getCellValue(Cell cell) {
        try {
            switch (cell.getCellType()) {
                case STRING:
                    return cell.getStringCellValue();
                case NUMERIC:
                    return String.valueOf(cell.getNumericCellValue());
                case BOOLEAN:
                    return String.valueOf(cell.getBooleanCellValue());
                case FORMULA:
                    return cell.getCellFormula();
                default:
                    return "";
            }
        } catch (Exception e) {
            logger.error("Error retrieving cell value", e);
            return "";
        }
    }

    public int getRowCount(String sheetName) {
        try {
            Sheet sheet = workbook.getSheet(sheetName);
            return (sheet != null) ? sheet.getLastRowNum() + 1 : 0;
        } catch (Exception e) {
            logger.error("Error retrieving row count for sheet: " + sheetName, e);
            return 0;
        }
    }

    public int getColumnCount(String sheetName, int rowNum) {
        try {
            Sheet sheet = workbook.getSheet(sheetName);
            Row row = (sheet != null) ? sheet.getRow(rowNum) : null;
            return (row != null) ? row.getLastCellNum() : 0;
        } catch (Exception e) {
            logger.error("Error retrieving column count for sheet: " + sheetName, e);
            return 0;
        }
    }
}
