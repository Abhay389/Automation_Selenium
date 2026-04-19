package Project.Session;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Takes_Screenshot {

	private static final int Session = 0;

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-blink-features=AutomationControlled"); // used for disable automation detection
		WebDriver driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		/*//Use interface TakesScreenshot and create reference variable/object ts
		TakesScreenshot ts=(TakesScreenshot)driver;
		File sourcefile=ts.getScreenshotAs(OutputType.FILE); 
		File targetfile= new File("C:/JAVA/MavenProject/Session/ScreenShot/fullpage.png");
		sourcefile.renameTo(targetfile); 
		
		
		//capture the ss for a specific section
		WebElement featureproducts=driver.findElement(By.xpath("//*[@id=\"header-inner\"]/div[1]"));
		File sfile=featureproducts.getScreenshotAs(OutputType.FILE);
		File tfile=new File("C:/JAVA/MavenProject/Session/ScreenShot/featureproducts.png");
		sfile.renameTo(tfile); */
		
		//capture the ss for a specific webElement
		WebElement featureproducts=driver.findElement(By.xpath("//*[@id=\\\"header-inner\\\"]/div[1]/h1"));
		File sfile= featureproducts.getScreenshotAs(OutputType.FILE);
		File tfile=new File("C:/JAVA/MavenProject/Session/ScreenShot/featureproducts.png");
		sfile.renameTo(tfile);

	}

}
