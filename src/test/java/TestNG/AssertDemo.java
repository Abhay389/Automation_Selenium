package TestNG;

import org.testng.Assert;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AssertDemo {
	//Hard Assertion
	@Test
	public void testMethod()
	{
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-blink-features=AutomationControlled"); // used for disable automation detection
		WebDriver driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		SoftAssert soft=new SoftAssert();
		driver.get("https://testautomationpractice.blogspot.com/");
		String expected="Automation Testing Practice1";
		String actual=driver.getTitle();
		//Compare the title(Hard)
		//Assert.assertEquals(actual, expected);
		//Compare the title(Soft)
		soft.assertEquals(actual, expected);
		//checking icon is present or not 
		WebElement button=driver.findElement(By.className("wikipedia-icon"));
		boolean b1=button.isDisplayed();
		
		//Hard Assertion
		//Assert.assertTrue(b1);
		//soft Assertion
		soft.assertTrue(b1);
		soft.assertAll();
	}

}
