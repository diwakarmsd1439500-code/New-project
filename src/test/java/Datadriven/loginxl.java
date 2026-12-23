package Datadriven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class loginxl {

	

	
	public void login(String uname,String pword) {
      System.setProperty("webdriver.chrome.driver","xldatadriven\\login_data.xlsx");

			
			WebDriver driver=new ChromeDriver();
			
			driver.get("https://www.saucedemo.com");
			
			WebElement username=driver.findElement(By.id("user-name"));
			
			username.sendKeys(uname);
			
			WebElement password =driver.findElement(By.id("password"));
			password.sendKeys(pword);
			
			WebElement login =driver.findElement(By.id("login-button"));
			login.click();
			
			
			
			
			
			
			
			
			
			
		}
	}

