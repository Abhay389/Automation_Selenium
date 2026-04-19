package TestNG;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import POModel.LoginPage;

public class TC_Login{
	
	
	WebDriver driver;
	
	
	@BeforeMethod
	public void setUp()
	{
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-blink-features=AutomationControlled"); // used for disable automation detection
		driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://project1.qualibytes.com/backend/admin/index.php");
	}
	@Test
	public void loginTest()
	{
		LoginPage pg = new LoginPage(driver);
		pg.setUsername("admin@mail.com");
		pg.setPassword("Password@123");
		pg.click();
		String expected="Hospital Management System -A Super Responsive Information";
		String actual=driver.getTitle();
		Assert.assertEquals(actual,expected);
		
	}
	

}
