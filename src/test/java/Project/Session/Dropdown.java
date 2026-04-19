package Project.Session;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/login/");
		driver.findElement(By.linkText("Create new account")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("_r_3_")).click();
		driver.findElement(By.xpath("//div[text()='21']")).click();
		driver.findElement(By.id("_r_9_")).click();
		driver.findElement(By.xpath("//div[text()='July']")).click();
		driver.findElement(By.id("_r_f_")).click();
		driver.findElement(By.xpath("//div[text()='2000']")).click();
		
		/*Select st=new Select(element);   This Select class will only work if the id is located under <Select> tag. but in this case it is present under div tag.
		st.selectByVisibleText("21");*/
		
		
		
		
		
		
		

	}

}
