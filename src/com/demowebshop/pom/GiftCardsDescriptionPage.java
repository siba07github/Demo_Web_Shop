package com.demowebshop.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class GiftCardsDescriptionPage {
	@FindBy(xpath = "//*[@class='recipient-name']")
	private WebElement recipientName;

	@FindBy(xpath = "//*[@class='recipient-email']")
	private WebElement recipientEmail;

	@FindBy(xpath = "//*[@class='message']")
	private WebElement messageBox;

	@FindBy(xpath = "//*[@value='Add to wishlist']")
	private WebElement addToWishlistButton;

	@FindBy(xpath = "//*[@class='content']")
	private WebElement successMessage;

	@FindBy(xpath = "//span[text()='Wishlist']")
	private WebElement wishlistLink;
	
	
	public GiftCardsDescriptionPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getRecipientName() {
		return recipientName;
	}

	public WebElement getRecipientEmail() {
		return recipientEmail;
	}

	public WebElement getMessageBox() {
		return messageBox ;
	}

	public WebElement getAddToWishlistButton() {
		return addToWishlistButton;
	}

	public String getSuccessMessage() {
		return successMessage.getText();
	}

	public WebElement getWishlistLink() {
		return wishlistLink;
	}
	
}
