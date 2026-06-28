package com.demowebshop.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ThankYouPage {
@FindBy(xpath= "//*[text()='Thank you']")
private WebElement thankYouMsg;
@FindBy(xpath="//*[@onclick=\\\"setLocation('/')\\\"]")
private WebElement continueBtn;

public ThankYouPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public void setpage() {
	thankYouMsg.getText();
	continueBtn.click();
}
}
