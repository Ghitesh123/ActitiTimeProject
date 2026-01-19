package com.actitime.pages;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UserPage {

	WebDriver driver;
	WebDriverWait wait;

	public UserPage(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//span[text()='Users']")
	private WebElement userTab;

	@FindBy(xpath = "//div[text()='New User']")
	private WebElement newUser;

	@FindBy(xpath = "(//input[@name='lastName'])[2]")
	WebElement lastNameField;

	@FindBy(xpath = "//input[@id='createUserPanel_emailField']")
	private WebElement emailField;

	@FindBy(xpath = "(//div[text()='-- department not assigned --'])[1]")
	private WebElement departmentDropDown;

	@FindBy(xpath = "//div[@id='createUserPanel_hireDatePlaceholder']")
	private WebElement calenderIcon;

	@FindBy(xpath = "//div[text()='Invitation will be sent to this user on the hire date, ']/../div/div/button/span[text()='OK']")
	private WebElement okButton;

	@FindBy(xpath = "//span[text()='Invite one more user']/../../div[@class='closeLink']/span")
	private WebElement closeButton;

	@FindBy(xpath = "//div[text()='Save & Send Invitation']")
	private WebElement saveAndSendInviation;

	@FindBy(xpath = "//div[text()='DELETE']")
	private WebElement deleteUser;

	private WebElement firstName() {
		return wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='createUserPanel_firstNameField']")));
	}

	private WebElement calenderDate(String date) {
		return driver.findElement(By.xpath(String.format("//td[@title='%s']", date)));
	}

	private WebElement department(String department) {
		return driver.findElement(By.xpath(String.format("//div[@class='item' and text()='%s']", department)));
	}

	private WebElement findUser(String name) {
		return driver.findElement(By.xpath(String.format("//span[contains(text(),'%s')]", name)));
	}

	public void clickOnUser() {
		userTab.click();
	}

	public void clickOnNewUser() {
		newUser.click();
	}

	public void enterFirstName(String firstname) {
		WebElement firstName = firstName();
		firstName.click();
		firstName.sendKeys(firstname);
	}

	public void enterLastName(String lastname) {
		lastNameField.sendKeys(lastname);

	}

	public void enterEmail(String email) {
		emailField.sendKeys(email);

	}

	public void selectDepartMent(String department) {
		Actions action = new Actions(driver);
		action.moveToElement(departmentDropDown);
		action.click().perform();
		department(department).click();
	}

	public void selectDate(String date) {
		Actions action = new Actions(driver);
		action.moveToElement(calenderIcon).click().perform();
		this.calenderDate(date).click();
	}

	public void clickOnSave() {
		saveAndSendInviation.click();
	}

	public void clickOnOkButton() {
		okButton.click();

	}

	public void clickOnCloseButton() {
		closeButton.click();
      wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//span[text()='Invite one more user']/../../div[@class='closeLink']/span")));
	}

	public void serachUser(String name) {
		Actions action = new Actions(driver);
		action = new Actions(driver);
		WebElement user = findUser(name);
		action.moveToElement(user).click().perform();

	}

	public void deleteUserButton() {
		deleteUser.click();
		wait.until(ExpectedConditions.alertIsPresent()).accept();
	}

}
