package com.demowebshop.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WishListPage {
	@FindBy(xpath = "//*[@class='product-picture']")
	private WebElement productPicture;
	
	public WishListPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public boolean getProductPicture() {
		return productPicture.isDisplayed();
	}
}
