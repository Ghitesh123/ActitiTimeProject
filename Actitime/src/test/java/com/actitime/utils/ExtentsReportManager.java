package com.actitime.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentsReportManager {

	public static ExtentReports extentReports;
	
	public static ExtentReports getReports() {
		

		if(extentReports==null) {
		ExtentSparkReporter extentSparkReporter =new ExtentSparkReporter(System.getProperty("user.dir")+"/reports/report.html");
	    extentSparkReporter.config().setDocumentTitle("Automation Test Result");
	    extentSparkReporter.config().setReportName(" Automation Test Report");
	    
	    extentReports=new ExtentReports();
	    extentReports.attachReporter(extentSparkReporter);
	    
	    extentReports.setSystemInfo("browser_name", "Chrome");
	    extentReports.setSystemInfo("Tester_name", "Hitesh Suryawanshi");
	    extentReports.setSystemInfo("url", "https");
		}
		return extentReports;
	}
	
}
