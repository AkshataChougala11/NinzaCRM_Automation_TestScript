package listeners;

import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.logging.FileHandler;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import BaseTest.BaseClassLatest;

public class ListenerImplementation implements ITestListener,ISuiteListener {

	public ExtentSparkReporter spark;
	public ExtentReports report;
	public ExtentTest test;
	@Override
	public void onStart(ISuite suite) {
		Date date=new Date();
		String newdate=date.toString().replace(" ", "_").replace(":", "_");
		
		spark=new ExtentSparkReporter("./AdvancedReports/reports_"+newdate+".html");
		spark.config().setDocumentTitle("Ninza CRM Reports");
		spark.config().setReportName("CRM Reports");
		spark.config().setTheme(Theme.DARK);
		
		report=new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Windows 11");
		
		Reporter.log("Report Config",true);
	}

	@Override
	public void onFinish(ISuite suite) {
		report.flush();
		Reporter.log("Report backup",true);
		
	}

	@Override
	public void onTestStart(ITestResult result) {
		String testname = result.getMethod().getMethodName();
		
		test=report.createTest(testname);
		test.log(Status.INFO, "===="+testname+"Execution Started=====");
		
		//Reporter.log("======"+testname+"Execution Started=====", true);
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String testname = result.getMethod().getMethodName();
		
		//Reporter.log("======"+testname+"Execution Success=====", true);
		test.log(Status.PASS, "===="+testname+"Execution Success=====");
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
        String testname = result.getMethod().getMethodName();
        
        Date date=new Date();
        String newDate=date.toString().replace(" ", "_").replace(":", "_");
        TakesScreenshot ts=(TakesScreenshot)BaseClassLatest.sdriver;
        String temp = ts.getScreenshotAs(OutputType.BASE64);
        test.addScreenCaptureFromBase64String(temp);
        
//          File perm=new File("./Screenshots/"+testname+newDate+".png");
//        try {
//			org.openqa.selenium.io.FileHandler.copy(temp, perm);
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		
		//Reporter.log("======"+testname+"Execution Fail=====", true); 
        test.log(Status.FAIL, "===="+testname+"Execution Failed=====");
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		
        String testname = result.getMethod().getMethodName();
		
		//Reporter.log("======"+testname+"Execution Skipped=====", true);
        test.log(Status.SKIP, "===="+testname+"Execution Skipped=====");
	}
	
	

}
