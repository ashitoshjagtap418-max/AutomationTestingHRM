package com.crm.Listners;

import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
 import com.crm.BaseClass.BaseClassLogin;

public class ExtentReportsForTestCases extends BaseClassLogin implements ITestListener{
    
	public static ExtentSparkReporter spark = null;
    public static ExtentReports report = null;
    public static ExtentTest test = null;
    
@Override
public void onTestStart(ITestResult result) {
	 String name = result.getMethod().getMethodName();
	 Reporter.log(name+"Is On start",true);
	 test = report.createTest(name);
	 
}

@Override
public void onTestSuccess(ITestResult result) {
	 String name = result.getMethod().getMethodName();
// 	   Reporter.log(name+"Is onTestSuccess",true); 
 	   test.log(Status.PASS ,name+"is passed ");
}

@Override
public void onTestFailure(ITestResult result) {
	   String date =  LocalDateTime.now().toString().replace(":", "-");
       String name = result.getMethod().getMethodName();
       String DynamicName = date+name;
       
       try {
		  Thread.sleep(2000);
		  
	} catch (InterruptedException e) {
		// TODO: handle exception
		e.printStackTrace();
	}
       
     //  Reporter.log(name+"Is onTestFailure ",true);
       TakesScreenshot ts = (TakesScreenshot) driver;
       String from = ts.getScreenshotAs(OutputType.BASE64);
       test.addScreenCaptureFromBase64String(from);
       test.log(Status.FAIL,name+"is Failed ");
       
//        try {
//			FileHandler.copy(from, to);
//		} catch (IOException e) {
//			// TODO: handle exception
//			e.printStackTrace();
//		}
    		   
}

@Override
public void onTestSkipped(ITestResult result) {
  	String name = result.getMethod().getMethodName();
// 	Reporter.log(name+"Is onTestSkipped",true);
  	test.log(Status.SKIP,name+"is Skipped ");
}

@Override
 public void onStart(ITestContext context) {
    Reporter.log("OnStart",true);
	    
	    spark = new ExtentSparkReporter(".\\src\\test\\resources\\Report\\OrangeHRM.html");
	    
	    spark.config().setDocumentTitle("OrangeHRM");
		   spark.config().setReportName("Mani Sir");
		   spark.config().setTheme(Theme.STANDARD);
		   
		     report = new ExtentReports();
		   // set system configuration 
		   
		   report.setSystemInfo("System Brand", "HP");
		   report.setSystemInfo("OS", "windows-11");
		   report.setSystemInfo("Browser", "Chrome-111");
		   // attach spark to report 
		   report.attachReporter(spark);
 }

@Override
public void onFinish(ITestContext context) {
	Reporter.log("OnFinish",true);
	    report.flush();
 }	
}
