package Project.Session;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Locators {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.navigate().to("https://www.saucedemo.com/v1/index.html");
		WebElement element=driver.findElement(By.id("user-name"));
		element.sendKeys("standard_user");
		WebElement element2=driver.findElement(By.id("password"));
		element2.sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		Thread.sleep(5000);
		//driver.findElement(By.linkText("Sauce Labs Backpack")).click();
		//driver.findElement(By.partialLinkText("Backpack")).click();
		driver.findElement(By.xpath("//*[@id=\"add-to-cart-sauce-labs-backpack\"]")).click();
		
		
		//driver.close();		
				
	}

}
