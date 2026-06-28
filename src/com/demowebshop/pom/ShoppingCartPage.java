package com.demowebshop.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ShoppingCartPage {
@FindBy(xpath="//tr[@class='cart-item-row']//img")
private WebElement bookPicture;
@FindBy(xpath="//input[@id='termsofservice']")
private WebElement termsAndConditionCheckBox;
@FindBy(xpath="//button[@id='checkout']")
private WebElement checkOutBtn;

public ShoppingCartPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public boolean setBookPicture() {
	return bookPicture.isDisplayed();
	
}
public void setCheckOut() {
	termsAndConditionCheckBox.click();
	checkOutBtn.click();
}
	
}
