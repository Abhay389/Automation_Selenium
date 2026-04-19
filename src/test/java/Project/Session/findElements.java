package Project.Session;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class findElements {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.calculator.net/");
		//This is collection List with only WebElements inside. We'll use <>Generics to see what types pf data will be stored in that list.
		List<WebElement> List=driver.findElements(By.tagName("a"));
		System.out.println(List.size());
				

	}

}
