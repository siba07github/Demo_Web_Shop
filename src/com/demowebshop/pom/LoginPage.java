package com.demowebshop.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	@FindBy(xpath = "//*[@id='Email']")
	private WebElement emailTextField;
	@FindBy(xpath = "//*[@id='Password']")
	private WebElement passwordTextField;
	@FindBy(xpath = "//*[@value='Log in']")
	private WebElement loginButton;
	
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	
	public void setLoginpage(String email, String password) {
		emailTextField.sendKeys(email);
		passwordTextField.sendKeys(password);
		
	}
	public void setLoginBtn() {
		loginButton.click();
	}
}
