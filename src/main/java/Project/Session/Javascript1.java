package Project.Session;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;


public class Javascript1 {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-blink-features=AutomationControlled"); // used for disable automation detection
		WebDriver driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		WebElement inputbox=driver.findElement(By.xpath("//*[@id=\"name\"]"));
		JavascriptExecutor js= (JavascriptExecutor)driver;
		//To send the text
		js.executeScript("arguments[0].setAttribute('value','Abhay')", inputbox);
		//To perform click operation
		WebElement button=driver.findElement(By.xpath("//*[@id=\"male\"]"));
		js.executeScript("arguments[0].click()", button);
		//To find the domain of the webpage
		String domain=js.executeScript("return document.domain;").toString();
		System.out.println(domain);
		//To find the url of of webpage
		String URL= js.executeScript("return document.URL;").toString();
		System.out.println(URL);
		String Title= js.executeScript("return document.title;").toString();
		System.out.println(Title);
		//To switch to alert
		js.executeScript("alert('Alert message to.');");
		//Navigate to different webpage
		js.executeScript("window.location='https://www.google.com/'");
		

	}

}
