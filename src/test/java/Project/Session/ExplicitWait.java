package Project.Session;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		WebDriverWait mywait=new WebDriverWait(driver,Duration.ofSeconds(10)); //Declaration
		driver.manage().window().maximize();
		((JavascriptExecutor) driver).executeScript(
	            "Object.defineProperty(navigator, 'webdriver', {get: () => undefined})"
	        );
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		WebElement txtusername=mywait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username"))); //use
		txtusername.sendKeys("Admin");
		WebElement txtpassword=mywait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password"))); //use
		txtpassword.sendKeys("admin123");
		WebElement txtlogin=mywait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")));
		txtlogin.click();


	}

}
