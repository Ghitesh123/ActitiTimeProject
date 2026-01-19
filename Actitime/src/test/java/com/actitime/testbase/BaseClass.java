package com.actitime.testbase;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.actitime.pages.LoginPage;
import com.actitime.pages.UserPage;
import com.actitime.user.DeleteUser;
import com.actitime.utils.ConfigReader;
import com.actitime.utils.ExcelLib;
import com.actitime.utils.ExtentsReportManager;
import com.aventstack.extentreports.ExtentReports;

public class BaseClass {

	public WebDriver driver;
	public WebDriverWait wait;
	public Actions action;
	public ExtentsReportManager extentReportManger;
	public ExtentReports extentReport;

	public LoginPage login;
	public UserPage user;
	public ConfigReader config;
	public ExcelLib lib;

	@BeforeSuite
	public void beforeSuiteSetup() {
		ConfigReader.loadConfig();
		extentReportManger=new ExtentsReportManager(); 
		extentReport=extentReportManger.getReports();
	}

	@BeforeClass
	public void openBrowser() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		login = new LoginPage(driver);
		user = new UserPage(driver);
		lib=new ExcelLib();

		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		action = new Actions(driver);

		driver.get(ConfigReader.getProperty("url"));
		driver.manage().window().maximize();
	}

	@BeforeMethod
	public void login() {
		login.loginToApplication(ConfigReader.getProperty("username"), ConfigReader.getProperty("password"));
		login.clickOnLoginButton();
	}

	@AfterMethod
	public void logout() {
		login.clickOnLogoutButton();
	}

	@AfterClass
	public void closeBrowser() {
		driver.quit();
	}
	
	@AfterSuite
	public void afterSuiteSetup() {
		extentReport.flush();
	}
}
