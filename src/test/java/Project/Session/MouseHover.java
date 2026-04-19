package Project.Session;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class MouseHover {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-blink-features=AutomationControlled"); // used for disable automation detection
		WebDriver driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		driver.manage().window().maximize();
		((JavascriptExecutor) driver).executeScript(
	            "Object.defineProperty(navigator, 'webdriver', {get: () => undefined})"
	        );
		driver.get("https://demo.opencart.com/");
		Thread.sleep(20000);
		WebElement button=driver.findElement(By.xpath("//*[@id=\"narbar-menu\"]/ul/li[1]/a"));
		WebElement mac=driver.findElement(By.xpath("//*[@id=\"column-left\"]/div[1]/a[3]"));
		Actions act=new Actions(driver);
		act.moveToElement(button).moveToElement(mac).click().build().perform();
		
	}

}
