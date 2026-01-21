package base;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelFunctions {
    public static Object[][] getSpecificRows(String fileName, String sheetName, int[] rowIndexes) throws IOException {
        ClassLoader classLoader = ExcelFunctions.class.getClassLoader();
        FileInputStream file = new FileInputStream(classLoader.getResource(fileName).getFile());
        Workbook workbook = new XSSFWorkbook(file);
        Sheet sheet = workbook.getSheet(sheetName);

        Object[][] data = new Object[rowIndexes.length][];
        for (int i = 0; i < rowIndexes.length; i++) {
            Row row = sheet.getRow(rowIndexes[i]);
            int colCount = row.getLastCellNum();
            Object[] rowData = new Object[colCount];

            for (int c = 0; c < colCount; c++) {
                Cell cell = row.getCell(c);
                rowData[c] = cell.toString();
            }
            data[i] = rowData;
        }

        workbook.close();
        file.close();
        return data;
    }

    private static Object getCellValue(Cell cell) {
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue();
                } else {
                    return String.valueOf((long) cell.getNumericCellValue());
                }
            case BOOLEAN:
                return cell.getBooleanCellValue();
            case FORMULA:
                return cell.getCellFormula();
            default:
                return "";
        }
    }
}
