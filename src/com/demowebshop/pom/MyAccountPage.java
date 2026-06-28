package com.demowebshop.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MyAccountPage {
@FindBy(xpath="//a[text()='Addresses']")
private WebElement addressLink;

public MyAccountPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public void setAddressLink() {
	addressLink.click();
}
}
