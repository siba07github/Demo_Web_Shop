package com.demowebshop.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddressPAge {
@FindBy(xpath="//input[@value='Add new']")
private WebElement addAddressBtn;

public AddressPAge(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public void setAddressBtn() {
	addAddressBtn.click();
}
}
