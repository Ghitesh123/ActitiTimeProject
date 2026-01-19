package com.actitime.pages;

import java.time.temporal.WeekFields;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	WebDriver driver;

	@FindBy(xpath = "//button[@data-testid='popup_menu_button_profile']")
	private WebElement profileIcon;

	@FindBy(xpath = "//div[text()='Logout']")
	private WebElement logout;

	@FindBy(xpath = "//div[text()='Login ']")
	private WebElement login;
	 
    @FindBy(id ="username" )
    private WebElement usernameField;
    
    @FindBy(name="pwd")
    private WebElement passwordField;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void loginToApplication(String userName, String password) {
		usernameField.sendKeys(userName);
		passwordField.sendKeys(password);

	}

	public void clickOnLoginButton() {
		login.click();
	}

	public void clickOnLogoutButton() {
		profileIcon.click();
		logout.click();
	}
}
