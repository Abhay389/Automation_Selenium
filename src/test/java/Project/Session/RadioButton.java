package Project.Session;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButton {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/login/");
		driver.findElement(By.linkText("Create new account")).click();
		driver.findElement(By.id("_R_mad6p4jikacppb6amH2_")).click();
		//Radio button changed to drop down currently.
		//driver.findElement(By.xpath("//*[@id=\"_R_mad6p4jikacppb6amH2_\"]/div/span[2]/span")).click();
		//for handling dynamic elements.
		//1. xpath with text() .....we'll use this method if we want to locate plain text on page.
		driver.findElement(By.xpath("//div[text()='Female']")).click();
		//2. xpath with contains
		//Eg: driver.findElement(By.xpath("//input[contains(@id,'u_0_4')]")).click();   'u_0_4' is just id's value that doesn't change.
		//3. xpath with starts.with() 
		//Eg: driver.findElement(By.xpath("//input[stats.with(@id,'u_0_4')]")).click(); 

	}

}
