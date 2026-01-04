package utilities;


import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.BaseClass;

public class ExtentReportManager implements ITestListener{
	
	public ExtentSparkReporter sparkreporter;
	public ExtentReports extent;
	public ExtentTest test;
	
	String repName;
	
	public void onStart(ITestContext testContext)
	{
		/*
		 SimpleDateFormat df = new SimpleDateFormat("yyyy.MM.dd.HH.ss");
		Date dt = new Date();
		String currentdatetimestamp=df.format(dt);
		*/
		String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.ss").format(new Date()); //timestamp of the report
		
		repName = "Test-Report-" + timestamp + ".html";
		sparkreporter = new ExtentSparkReporter(".\\reports\\" + repName); //specified the location of the report
		
		sparkreporter.config().setDocumentTitle("OpenCart Automation Report"); //Title of report
		sparkreporter.config().setReportName("OpenCart Functional Testing"); //Populate common info on the report
		//sparkreporter.config().setTheme(Theme.DARK); //creating test case entries in the report and update status of the test methods
		sparkreporter.config().setTheme(Theme.DARK); 
		
		
		extent=new ExtentReports();
		extent.attachReporter(sparkreporter);
		extent.setSystemInfo("Application", "OpenCart");
		extent.setSystemInfo("Module", "Admin");
		extent.setSystemInfo("Sub Module", "Customers");
		extent.setSystemInfo("Username", System.getenv("user.name"));
		extent.setSystemInfo("Environment", "QA");
		
		String os = testContext.getCurrentXmlTest().getParameter("os");
		extent.setSystemInfo("Operating System", os);
		
		String browser = testContext.getCurrentXmlTest().getParameter("browser");
		extent.setSystemInfo("Browser", browser);
		
		List<String> includedGroups=testContext.getCurrentXmlTest().getIncludedGroups();
		if(!includedGroups.isEmpty()) {
			extent.setSystemInfo("Groups", includedGroups.toString());
		}
	}
		public void onTestSuccess(ITestResult result) 
		{
			test=extent.createTest(result.getTestClass().getName()); //create a new entry in the report
			test.assignCategory(result.getMethod().getGroups());
			test.log(Status.PASS,result.getName()+"got successfully executed"); //Update status pass/fail/skipped
			
		  }
		public void onTestFailure(ITestResult result) 
		{
			test=extent.createTest(result.getTestClass().getName()); //create a new entry in the report
			test.assignCategory(result.getMethod().getGroups());
			
			test.log(Status.FAIL,result.getName()+"got Failed"); //Update status pass/fail/skipped
			test.log(Status.INFO, result.getThrowable().getMessage());
			try
			{
				String imgpath = new BaseClass().captureScreen(result.getName());
				test.addScreenCaptureFromPath(imgpath);
			}
			catch(IOException e1)
			{
				e1.printStackTrace();
			}
		 }
		public void onTestSkipped(ITestResult result) 
		{
			test=extent.createTest(result.getTestClass().getName()); //create a new entry in the report
			test.assignCategory(result.getMethod().getGroups());
			test.log(Status.SKIP,result.getName()+"got Skipped"); //Update status pass/fail/skipped
			test.log(Status.INFO, result.getThrowable().getMessage());
		 }
		public void onFinish(ITestContext context) 
		{
			extent.flush(); //consolidate all the information from the report and finally it'll generate it
			
			//Below code is to open the report automatically once the execution is completed
			String pathOfExtentReport = System.getProperty("user.dir")+"\\reports\\"+repName;
			File extentReport = new File(pathOfExtentReport);
			try
			{
				Desktop.getDesktop().browse(extentReport.toURI());
			}
			catch(IOException e)
			{
				e.printStackTrace();
			}
	    }
  }

