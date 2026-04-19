package Project.Session;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DatePicker {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-blink-features=AutomationControlled"); // used for disable automation detection
		WebDriver driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://jqueryui.com/datepicker/");
		driver.switchTo().frame(0);
		//Method1
		//driver.findElement(By.xpath("//*[@id=\"datepicker\"]")).sendKeys("04/05/2026");
		
		//Method2
		driver.findElement(By.xpath("//*[@id=\"datepicker\"]")).click();
		String day="17";
		String month="July";
		String year="2021";
		//select month&year
		while(true)
		{
			String currentmonth=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			String currentyear=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			if(currentmonth.equals(month)&& currentyear.equals(year))
			{
				break;
			}
			//driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();
		}	
		//Select the date	
		List<WebElement> alldate= driver.findElements (By.xpath("//table[@class='ui-datepicker-calendar']//tBody//tr/td//a"));
		for(WebElement dt:alldate)
			if(dt.getText().equals(day))
			{
				dt.click();
				break;
			}
		
		
		
		

	}

}
