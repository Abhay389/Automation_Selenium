package TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependsOnMethods {
	@Test(dependsOnMethods = {"test2"}) //Now test1 will not execute bcuz test2 will fail, it'll execute only if test2 passes.we can also pass multiple parameters
	public void test1()
	{
		System.out.println("This is test1");
	}
	@Test
	public void test2()
	{
		System.out.println("This is test2");
		Assert.assertTrue(false);
	}
	@Test
	public void test3()
	{
		System.out.println("This is test3");
	}
	



}
