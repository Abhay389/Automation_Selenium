package TestNG;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Annotation {
	//This is the order of execution of annotations
	@BeforeSuite
	public void test1()
	{
		System.out.println("This is Suite");
	}
    @BeforeTest
    public void test2()
    {
    	System.out.println("This is Test");
    }
    @BeforeClass
    public void test3()
    {
    	System.out.println("This is Class");
    }
    @BeforeMethod
    public void test4()
    {
    	System.out.println("This is Brfore Method");
    }
    @Test
    public void test5()
    {
    	System.out.println("This is Test Method");
    }
    @AfterMethod
    public void test6()
    {
    	System.out.println("This is After Method");
    }
    @AfterClass
    public void test7()
    {
    	System.out.println("This is After Class");
    }
    @AfterTest
    public void test8()
    {
    	System.out.println("This is After Test");
    }
    @AfterSuite
    public void test9()
    {
    	System.out.println("This is After Suite");
    }
    
    
}
