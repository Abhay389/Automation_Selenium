package Project.Session;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-blink-features=AutomationControlled"); // used for disable automation detection
		WebDriver driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://practice.expandtesting.com/drag-and-drop-circles?utm_source=chatgpt.com");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,400)");
		driver.findElement(By.xpath("//*[@id=\"dismiss-button-element\"]/div")).click();
		
		WebElement Red=driver.findElement(By.xpath("//*[@id=\"source\"]/div[1]"));
		WebElement container1=driver.findElement(By.xpath("//*[@id=\"target\"]"));
		Actions act=new Actions(driver);
		act.dragAndDrop(Red,container1).build().perform();
		   
		   
		   

	}

}
