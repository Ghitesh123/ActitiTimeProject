package com.actitime.user;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.actitime.testbase.BaseClass;

public class DeleteUser extends BaseClass {

	@Test
	public void deleteUser() {
    user.clickOnUser();
    user.serachUser("hitesh");
    user.deleteUserButton();
   
	}

}
