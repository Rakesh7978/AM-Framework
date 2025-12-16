package genericUtility;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListnersImplementation implements ITestListener {

	ExtentReports reports;
	ExtentTest test;
	
	@Override
	public void onTestStart(ITestResult result) {
		
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName +"-----Started");
		
		test = reports.createTest(methodName);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName +"-----Passed");
		test.log(Status.PASS, methodName +"-----Passed");
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName +"-----Failed");
		test.log(Status.FAIL, methodName +"-----Failed");
		test.log(Status.INFO, result.getThrowable());
		
		WebdriverUtility wutil = new WebdriverUtility();
		JavaUtility jutil = new JavaUtility();
		
		String Screenshotname = methodName+"-"+jutil.toGetSystemDateAndTime();
		try {
			String path = wutil.toTakeScreenshot(BaseClass.sDriver, Screenshotname);
			test.addScreenCaptureFromPath(path);
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println(methodName +"-----Skipped");
		test.log(Status.SKIP, methodName +"-----Skipped");
		test.log(Status.INFO, result.getThrowable());
		
		
	}

	@Override
	public void onStart(ITestContext context) {
		
		System.out.println("----Suite Execution Started----");
		
		//ExtentSparkReporter
		ExtentSparkReporter htmlReport = new ExtentSparkReporter("./ExtentReports/Reports-"+new JavaUtility().toGetSystemDateAndTime()+".html");
		htmlReport.config().setDocumentTitle("VTiger Execution Report");
		htmlReport.config().setTheme(Theme.DARK);
		htmlReport.config().setReportName("VTIGER EXECUTION REPORT");
		
		//ExtentReports
		reports = new ExtentReports();
		reports.attachReporter(htmlReport);
		
		reports.setSystemInfo("Base Url", "http://localhost:8888");
		reports.setSystemInfo("Base Browser", "Chrome");
		reports.setSystemInfo("Username", "admin");
		reports.setSystemInfo("Password", "password");
		reports.setSystemInfo("Reporter Name", "Rakesh");
	}

	@Override
	public void onFinish(ITestContext context) {
		
		System.out.println("----Suite Execution Finished----");
		reports.flush();
		
		
	}
	
	

}
