package com.demowebshop.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class AddNewAddressPage {
	@FindBy(xpath = "//input[@id='Address_FirstName']")
	private WebElement firstNameTextField;

	@FindBy(xpath = "//input[@id='Address_LastName']")
	private WebElement lastNameTextField;

	@FindBy(xpath = "//input[@id='Address_Email']")
	private WebElement emailTextField;

	@FindBy(xpath = "//select[@id='Address_CountryId']")
	private WebElement countryDropdown;

	@FindBy(xpath = "//input[@id='Address_City']")
	private WebElement cityTextField;

	@FindBy(xpath = "//input[@id='Address_Address1']")
	private WebElement addressLineOneTextField;

	@FindBy(xpath = "//input[@id='Address_ZipPostalCode']")
	private WebElement postalCodeTextField;

	@FindBy(xpath = "//input[@id='Address_PhoneNumber']")
	private WebElement phoneNumberTextField;

	@FindBy(xpath = "//input[@value='Save']")
	private WebElement saveButton;

	
	public AddNewAddressPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	
	public void setNewAddress(String fname, String lname, String email, String dropdownValue, String city, String address, String postal, String phoneNo ) {
		
		firstNameTextField.sendKeys(fname);
	    lastNameTextField.sendKeys(lname);
	    emailTextField.sendKeys(email);

	    Select countrySelect = new Select(countryDropdown);
	    countrySelect.selectByValue(dropdownValue);

	    cityTextField.sendKeys(city);
	    addressLineOneTextField.sendKeys(address);
	    postalCodeTextField.sendKeys(postal);
	    phoneNumberTextField.sendKeys(phoneNo);

	    saveButton.click();
	}
	
}
