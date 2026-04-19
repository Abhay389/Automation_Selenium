package Project.Session;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Doubleclick {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-blink-features=AutomationControlled"); // used for disable automation detection
		WebDriver driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
		//driver.switchTo().frame(0); or we can use this to switch into iframe.
		WebElement element=driver.findElement(By.id("iframeResult"));
		driver.switchTo().frame(element);
		WebElement Field1=driver.findElement(By.xpath("//*[@id=\"field1\"]"));
		WebElement button=driver.findElement(By.xpath("/html/body/button"));
		Field1.clear();
		Field1.sendKeys("Abhay");
		Actions act=new Actions(driver);
		act.doubleClick(button).build().perform();

	}

}
