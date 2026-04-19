package Project.Session;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Color {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-blink-features=AutomationControlled"); // used for disable automation detection
		WebDriver driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://blazedemo.com/");
		WebElement e=driver.findElement(By.xpath("/html/body/div[3]/form/div/input"));
		String bgcolor=e.getCssValue("background-color");
		System.out.println(bgcolor);
		
		String BGcolor= org.openqa.selenium.support.Color.fromString(bgcolor).asHex();
		System.out.println(BGcolor);
		
		
		

	}

}
