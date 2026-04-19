package Project.Session;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class RightClick {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-blink-features=AutomationControlled"); // used for disable automation detection
		WebDriver driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
        WebElement rightbutton=driver.findElement(By.xpath("/html/body/div/section/div/div/div/p/span"));
        WebElement click1= driver.findElement(By.xpath("/html/body/ul/li[3]"));
        Actions Act1=new Actions(driver);
        Act1.contextClick(rightbutton).moveToElement(click1).click().build().perform();
        
        Thread.sleep(1000);
        driver.switchTo().alert().accept(); // or we can use .moveToElement(click1).click()
	}

}
