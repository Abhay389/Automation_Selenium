package TestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class Logins {
	
	@Test
	public void LoginHRM()
	{
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-blink-features=AutomationControlled"); // used for disable automation detection
		WebDriver driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		Readconfig config=new Readconfig();
		
		driver.get(config.getURL());
		driver.findElement(By.id("emailaddress")).sendKeys(config.getUserName());
		driver.findElement(By.name("ad_pwd")).sendKeys(config.getPassword());
		driver.findElement(By.name("admin_login")).click();
		
		
	}

}
