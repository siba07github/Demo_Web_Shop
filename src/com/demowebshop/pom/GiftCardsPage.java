package com.demowebshop.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class GiftCardsPage {
	@FindBy(xpath = "(//div[@class='product-grid']//div[@class='picture']//img)[1]")
	private WebElement firstProductImage;
	
	public GiftCardsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void setFirstProductImage() {
		firstProductImage.click();
	}
}
