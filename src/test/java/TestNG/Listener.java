package TestNG;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
public class Listener implements ITestListener {
	
	ExtentSparkReporter htmlReporter;
	ExtentReports reports;
	ExtentTest test;
	
	
	
	public void ConfigureReport()
	{
		htmlReporter=new ExtentSparkReporter("Extent Report using Lsr");
		reports= new ExtentReports();
		reports.attachReporter(htmlReporter);
		// add System information
		reports.setSystemInfo("Machine", "testpc");
		reports.setSystemInfo("OS", "Windows");
		reports.setSystemInfo("Browser", "Chrome");
		reports.setSystemInfo("Username", "Abhay");
		reports.setSystemInfo("class", "Automation");
		//change the look and filed
		htmlReporter.config().setDocumentTitle("Extent Report");
		htmlReporter.config().setReportName("Automation");
		htmlReporter.config().setTheme(Theme.DARK);		
	}

	@Override
	public void onTestStart(ITestResult result) {   //Now we'll use Listener class to generate the Extent report
		// TODO Auto-generated method stub
		System.out.println("On Test Start method executed");
		test=reports.createTest(result.getName());
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		System.out.println("On completed");
		reports.flush();
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		test.log(Status.SKIP,MarkupHelper.createLabel("Name of the method skip:"+result.getName(),ExtentColor.YELLOW));
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		System.out.println("Name of the method passed"+result.getName());
		
		test.log(Status.PASS,MarkupHelper.createLabel("Name of the method pass:"+result.getName(),ExtentColor.GREEN));
	}

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		System.out.println("Name of the method passed"+result.getName());
		test.log(Status.FAIL,MarkupHelper.createLabel("Name of the method fail:"+result.getName(),ExtentColor.RED));
	}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		ConfigureReport();
		System.out.println("On Start method executed");
	}
	
	
	
	
	

}
