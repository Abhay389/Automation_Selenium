package TestNG;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtendReportDemo {
	
	
	ExtentSparkReporter htmlReporter;
	ExtentReports reports;
	ExtentTest test;
	
	@BeforeTest
	public void startReport()
	{
		htmlReporter=new ExtentSparkReporter("Extent Report.html");
		reports= new ExtentReports();
		reports.attachReporter(htmlReporter);
		// add enviromental details
		reports.setSystemInfo("Machine", "testpc");
		reports.setSystemInfo("OS", "Windows");
		reports.setSystemInfo("Browser", "Chrome");
		reports.setSystemInfo("Username", "Abhay");
		reports.setSystemInfo("class", "Automation");
		
		htmlReporter.config().setDocumentTitle("Extent Listener Report Demo");
		htmlReporter.config().setReportName("This is my first report");
		htmlReporter.config().setTheme(Theme.DARK);
		
	}
	
	@Test
	public void LaunchBrowser()
	{
		test =reports.createTest("Launch the Browser");
		Assert.assertTrue(true);
	}
	@Test
	public void verifyTitle()
	{
		test =reports.createTest("Verify the Title of WebPage");
		Assert.assertTrue(false);
	}
	
	@AfterMethod
	public void getTestResult(ITestResult result)
	{
		if(result.getStatus()==ITestResult.FAILURE)
		{
			test.log(Status.FAIL,MarkupHelper.createLabel(result.getName()+"Fail",ExtentColor.RED));
		}
		else if(result.getStatus()==ITestResult.SUCCESS)
		{
			test.log(Status.FAIL,MarkupHelper.createLabel(result.getName()+"PASS",ExtentColor.GREEN));
		}
	}
	@AfterTest
	public void tearDown()
	{
		reports.flush();
	}

	

}
