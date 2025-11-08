package api.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
	
import java.text.SimpleDateFormat;
import java.util.Date;

	public class ReportManger implements ITestListener {

	    private ExtentReports extent;
	    private ExtentTest test;

	    // Method to create report with timestamp
	    public void createReport() {
	        String timeStamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
	        String reportPath = System.getProperty("user.dir") + "/reports/ExtentReport_" + timeStamp + ".html";

	        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
	        sparkReporter.config().setDocumentTitle("Automation Test Report");
	        sparkReporter.config().setReportName("Test Execution Report");
	        
	        sparkReporter.config().setTheme(Theme.STANDARD); // Set the theme of the report to dark
			sparkReporter.config().setReportName("Sports_Jam"); // Set the report name
			sparkReporter.config().setDocumentTitle("Sports_Jam_Reports"); // Set the document title
			sparkReporter.config().setTimeStampFormat("dd/MM/yyyy hh:mm:ss"); // Set the timestamp format
			
	        extent = new ExtentReports();
	        extent.attachReporter(sparkReporter);
	        extent.setSystemInfo("OS", System.getProperty("os.name"));
	        extent.setSystemInfo("Java Version", System.getProperty("java.version"));
	    }

	    @Override
	    public void onStart(ITestContext context) {
	        createReport();
	    }

	    @Override
	    public void onTestStart(ITestResult result) {
	        test = extent.createTest(result.getMethod().getMethodName());
	    }

	    @Override
	    public void onTestSuccess(ITestResult result) {
	        test.log(Status.PASS, "Test Passed: " + result.getMethod().getMethodName());
	    }

	    @Override
	    public void onTestFailure(ITestResult result) {
	        test.log(Status.FAIL, "Test Failed: " + result.getMethod().getMethodName());
	        test.log(Status.FAIL, "Reason: " + result.getThrowable());
	    }

	    @Override
	    public void onTestSkipped(ITestResult result) {
	        test.log(Status.SKIP, "Test Skipped: " + result.getMethod().getMethodName());
	    }

	    @Override
	    public void onFinish(ITestContext context) {
	        extent.flush(); // Finalize the report
	    }
	}

