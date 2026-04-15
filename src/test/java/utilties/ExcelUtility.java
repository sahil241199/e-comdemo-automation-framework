package utilties;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.*;

public class ExcelUtility {

    private String path;

    public ExcelUtility(String path) {
        this.path = path;
    }

    // Get total row count in a sheet
    public int getRowCount(String sheetName) throws IOException {
        try (FileInputStream fi = new FileInputStream(path);
             XSSFWorkbook workbook = new XSSFWorkbook(fi)) {

            XSSFSheet sheet = workbook.getSheet(sheetName);
            return sheet.getLastRowNum();
        }
    }

    // Get total cell count in a row
    public int getCellCount(String sheetName, int rownum) throws IOException {
        try (FileInputStream fi = new FileInputStream(path);
             XSSFWorkbook workbook = new XSSFWorkbook(fi)) {

            XSSFSheet sheet = workbook.getSheet(sheetName);
            XSSFRow row = sheet.getRow(rownum);
            return (row != null) ? row.getLastCellNum() : 0;
        }
    }

    // Get cell data as string
    public String getCellData(String sheetName, int rownum, int colnum) throws IOException {
        try (FileInputStream fi = new FileInputStream(path);
             XSSFWorkbook workbook = new XSSFWorkbook(fi)) {

            XSSFSheet sheet = workbook.getSheet(sheetName);
            XSSFRow row = sheet.getRow(rownum);
            XSSFCell cell = (row != null) ? row.getCell(colnum) : null;

            DataFormatter formatter = new DataFormatter();
            return (cell != null) ? formatter.formatCellValue(cell) : "";
        }
    }

    // Set cell data
    public void setCellData(String sheetName, int rownum, int colnum, String data) throws IOException {
        File file = new File(path);
        if (!file.exists()) {
            try (XSSFWorkbook workbook = new XSSFWorkbook();
                 FileOutputStream fo = new FileOutputStream(path)) {
                workbook.write(fo); // create empty file
            }
        }

        try (FileInputStream fi = new FileInputStream(path);
             XSSFWorkbook workbook = new XSSFWorkbook(fi)) {

            XSSFSheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) sheet = workbook.createSheet(sheetName);

            XSSFRow row = sheet.getRow(rownum);
            if (row == null) row = sheet.createRow(rownum);

            XSSFCell cell = row.createCell(colnum);
            cell.setCellValue(data);

            try (FileOutputStream fo = new FileOutputStream(path)) {
                workbook.write(fo);
            }
        }
    }

    // Fill green color in a cell
    public void fillGreenColor(String sheetName, int rownum, int colnum) throws IOException {
        fillCellColor(sheetName, rownum, colnum, IndexedColors.GREEN);
    }

    // Fill red color in a cell
    public void fillRedColor(String sheetName, int rownum, int colnum) throws IOException {
        fillCellColor(sheetName, rownum, colnum, IndexedColors.RED);
    }

    // Helper method for coloring cells
    private void fillCellColor(String sheetName, int rownum, int colnum, IndexedColors color) throws IOException {
        try (FileInputStream fi = new FileInputStream(path);
             XSSFWorkbook workbook = new XSSFWorkbook(fi)) {

            XSSFSheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) return;

            XSSFRow row = sheet.getRow(rownum);
            if (row == null) return;

            XSSFCell cell = row.getCell(colnum);
            if (cell == null) return;

            CellStyle style = workbook.createCellStyle();
            style.setFillForegroundColor(color.getIndex());
            style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            cell.setCellStyle(style);

            try (FileOutputStream fo = new FileOutputStream(path)) {
                workbook.write(fo);
            }
        }
    }
}
