package data_driven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class login {
	
	String[][]data= {
			
			{"standard_user","roungpassword"},
			{"roungpassword","locked_out_user"},
			{"roungpassword","roungpassword"},
			{"standard_user","secret_sauce"}
	};
	
	@DataProvider(name="logindata")
	public String[][]dataProvider(){
		return data;
		
	}
	
	@Test(dataProvider = "logindata")
	public void login(String username,String password) {
		
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		
		WebElement username1=driver.findElement(By.id("user-name"));
		
		username1.sendKeys(username);
		
		WebElement password1=driver.findElement(By.id("password"));
		password1.sendKeys(password);
		
		WebElement loginbutton=driver.findElement(By.id("login-button"));
		loginbutton.click();
	}

}
