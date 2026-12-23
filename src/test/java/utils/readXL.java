package utils;

import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class readXL {

	public static void main(String[] args) throws IOException {
		
		String fileLocation ="./xldatadriven/login_data.xlsx";

		XSSFWorkbook wbook=new XSSFWorkbook(fileLocation);
		
		XSSFSheet sheetAt = wbook.getSheetAt(0);
		
		XSSFRow row = sheetAt.getRow(1);
		XSSFCell cell = row.getCell(0);
		String value = cell.getStringCellValue();
		System.out.println(value);
	}

}
