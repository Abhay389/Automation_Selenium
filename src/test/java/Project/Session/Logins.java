package Project.Session;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

public class Logins {

	public static void main(String[] args) throws InterruptedException {
		
		//ChromeOptions options=new CromeOptions(); we'll import ChromeOptions first.
		//options.addArguments("--remote-allow-origins*"); This will be added if we get error while launching chrome. and We'll pass "Chromedriver(options)" in next line
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize(); // use minimize if want to minimize
		
		driver.get("https://www.youtube.com/");
		Thread.sleep(5000);
		
		driver.navigate().to("https://www.google.com/");
		//Thread.sleep(2000);
		//driver.navigate().back();
		
		
		//driver.navigate().forward();
		
		String title=driver.getTitle();
		System.out.println(title);
		
		System.out.println(driver.getCurrentUrl());
		Thread.sleep(5000);
		driver.close();
		
		
		

	}

}
