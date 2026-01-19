package com.actitime.user;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.actitime.testbase.BaseClass;
import com.actitime.utils.ExtentsReportManager;
import com.actitime.utils.TestListener;

@Listeners(TestListener.class)
public class CreateUser extends BaseClass {

	@Test
	public void createUser() throws InterruptedException {
		
	    int lastRow=lib.getLastRowNumber("Sheet1");
	    for(int i=1;i<=lastRow;i++) {
	    String un,pw,em=null;
		user.clickOnUser();
	    user.clickOnNewUser();		
	    un= lib.getExcelData("Sheet1",i , 0);
	    pw=lib.getExcelData("Sheet1", i, 1);
	    em=lib.getExcelData("Sheet1", i, 2);
		user.enterFirstName(un);
		user.enterLastName(pw);
		user.enterEmail(em);
	    user.selectDepartMent("Production");
	    user.selectDate("January 23, 2026");
		user.clickOnSave();
		user.clickOnOkButton();
		user.clickOnCloseButton();
		
	    }
	}
}
