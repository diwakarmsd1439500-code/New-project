package data_driven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class parameter_testng {

	@Test
	@Parameters({"UserName","Password"})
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
