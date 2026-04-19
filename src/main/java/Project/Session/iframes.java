package Project.Session;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class iframes {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.rediff.com/");
		//Switch to the frame with parameters id or name. .....1
		//driver.switchTo().frame("moneyiframe");
		//Switch to the frame with parameters index no......2	
		//driver.switchTo().frame(0);
		//create a WebElement variable and then pass it to frame.....3
		WebElement element=driver.findElement(By.id("moneyiframe"));
		driver.switchTo().frame(element);
		String NSE=driver.findElement(By.id("nseindex")).getText();
		System.out.println(NSE);
		driver.switchTo().defaultContent();

	}

}
