package Utilities;

import org.apache.poi.ss.usermodel.*;
import java.io.FileInputStream;
import java.util.*;

public class ExcelReader {

    // Generic method to read data from any Excel file & sheet
	private static List<Map<String, String>> readExcelData(String filePath, String sheetName) {
	    List<Map<String, String>> dataList = new ArrayList<>();
	    DataFormatter formatter = new DataFormatter(); // Keeps Excel formatting

	    try (FileInputStream fis = new FileInputStream(filePath);
	         Workbook workbook = WorkbookFactory.create(fis)) {

	        Sheet sheet = workbook.getSheet(sheetName);
	        Row headerRow = sheet.getRow(0);

	        for (int i = 1; i <= sheet.getLastRowNum(); i++) {
	            Map<String, String> rowMap = new LinkedHashMap<>();
	            Row currentRow = sheet.getRow(i);

	            for (int j = 0; j < headerRow.getLastCellNum(); j++) {
	                String key = formatter.formatCellValue(headerRow.getCell(j));
	                Cell cell = currentRow.getCell(j);

	                String value = formatter.formatCellValue(cell); // preserves exact format
	                rowMap.put(key, value);
	            }
	            dataList.add(rowMap);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return dataList;
	}


    // Method to read HotelBookingData.xlsx
    public static List<Map<String, String>> getHotelBookingData(String sheetName) {
        String filePath = "src/test/resources/testdata/HotelBookingData.xlsx"; // Update path if needed
        return readExcelData(filePath, sheetName);
    }

    // Method to read TicketBookingData.xlsx
    public static List<Map<String, String>> getTicketBookingData(String sheetName) {
        String filePath = "src/test/resources/testdata/TicketBookingData.xlsx"; // Update path if needed
        return readExcelData(filePath, sheetName);
    }
}
