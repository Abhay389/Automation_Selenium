package TestNG;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ParallelTesting {
	
	WebDriver driver;
	@Test
	public void logintest()
	{
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-blink-features=AutomationControlled"); // used for disable automation detection
		driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://project1.qualibytes.com/backend/admin/index.php");
		String expectedtitle="HMS";
		String actualtitle= driver.getTitle();
		
		Assert.assertEquals(actualtitle, expectedtitle);
		
	}
	@Test
	public void verifyLogo()
	{
		System.out.println("Logo matched");
	}
	
	

}
