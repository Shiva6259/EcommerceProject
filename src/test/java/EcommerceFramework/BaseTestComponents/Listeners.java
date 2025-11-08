package EcommerceFramework.BaseTestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import BaseTestComponents.BaseTest;
import resources.ExtentReporterNG;

public class Listeners extends BaseTest implements ITestListener{
	ExtentTest test;
	ThreadLocal<ExtentTest> report=new ThreadLocal<ExtentTest>();
	
	ExtentReports extent=ExtentReporterNG.getReportObject();
	@Override
	public void onTestStart(ITestResult result) {
		test=extent.createTest(result.getMethod().getMethodName());
		report.set(test);
	}
	@Override
	public void onTestSuccess(ITestResult result) {
		test.log(Status.PASS,"test passed");
	}
	@Override
	public void onTestFailure(ITestResult result) {
		report.get().fail(result.getThrowable());
		//screenshot
		try {
			driver=(WebDriver)result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		try {
			String filepath=getScreenShot(result.getMethod().getMethodName(),driver);
		} catch (IOException e) {
			e.printStackTrace();
		}
		String filepath=null;
		report.get().addScreenCaptureFromPath(filepath,result.getMethod().getMethodName());
	}
	@Override
	public void onTestSkipped(ITestResult result) {
		
	}
	@Override
	public void onFinish(ITestContext context) {
		extent.flush();
	}
}
