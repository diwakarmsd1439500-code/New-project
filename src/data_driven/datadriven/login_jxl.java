package datadriven;

import java.io.FileInputStream;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;

import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;

public class login_jxl {

	
	String[][]data=null;
	
	@DataProvider(name="loginData")
	public String[][]dataprovider()throws BiffException,IOException{
		data=getexcel();
		return data;
	}
	
	
	
	
	public String[][] getexcel() throws BiffException, IOException {
		
		
		FileInputStream f=new FileInputStream("C:\\Users\\DIVAKAR\\Documents\\chromedriver-win32\\DataProvider\\XLSX Worksheet (.xlsx)");
		Workbook w=Workbook.getWorkbook(f);
		Sheet s=w.getSheet(0);
		
		int rows=s.getRows();
		int colume=s.getColumns();
		String[][]testData=new String[rows-1][colume];
		
		
		for(int i=1;i<rows;i++) {
			for(int k=0;k<colume;k++) {
				testData[i-1] [k]=s.getCell(k,i).getContents();
			}
		}
		return testData;
		
		
		
		
	}
	
	public void login  (String username,String password) {
		
		WebDriver driver=new ChromeDriver();
		driver.get(");
	}
}
