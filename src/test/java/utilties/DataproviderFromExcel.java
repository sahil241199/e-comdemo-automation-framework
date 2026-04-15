package utilties;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

public class DataproviderFromExcel {

	@DataProvider(name="LoginData")
	public Object[][] getData() throws IOException {
	    String excelpath = System.getProperty("user.dir") + "\\testData\\testdata.xlsx";
	    try (FileInputStream fi = new FileInputStream(excelpath);
	         XSSFWorkbook workbook = new XSSFWorkbook(fi)) {

	        XSSFSheet sheet = workbook.getSheet("Sheet1"); 
	        int rowCount = sheet.getLastRowNum();
	        int colCount = sheet.getRow(0).getLastCellNum();

	        Object[][] data = new Object[rowCount][colCount];
	        for (int i = 1; i <= rowCount; i++) {
	            for (int j = 0; j < colCount; j++) {
	                data[i - 1][j] = sheet.getRow(i).getCell(j).toString();
	            }
	        }
	        return data;

	    } catch (Exception e) {
	        e.printStackTrace(); // This will show exactly why it fails
	        throw e;
	    }
	} 
}

