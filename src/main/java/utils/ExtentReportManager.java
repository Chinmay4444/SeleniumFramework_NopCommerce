package utils;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

	private static ExtentReports extent;
	private static ExtentTest test;
	
	public static ExtentReports getReportInstance()
	{
		if(extent==null)
		{
			String timestamp=new SimpleDateFormat("yyyy-mm-dd_hh-mm-ss").format(new Date());
			String ReportPath="reports/ExtentReport_"+timestamp+".html";
			ExtentSparkReporter reporter=new ExtentSparkReporter(ReportPath);
			
			reporter.config().setDocumentTitle("Automation test report");
			reporter.config().setReportName("Test execution report");
			
			extent=new ExtentReports();
			extent.attachReporter(reporter);
		}
		return extent;
	}
	
	public static ExtentTest CreateTest(String testname)
	{
		
		test=getReportInstance().createTest(testname);
		return test;
	}
	
	public static String captureScreenshot(WebDriver driver, String screenshotName)
	{
		try
		{
			String path="";
			return path;
		}
		catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
}
