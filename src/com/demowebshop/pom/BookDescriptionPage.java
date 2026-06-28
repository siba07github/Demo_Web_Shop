package com.demowebshop.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BookDescriptionPage {
@FindBy(xpath="//div[@class='add-to-cart-panel']//input[@value='Add to cart']")
private WebElement addToCartBtn;
@FindBy(xpath="//p[@class='content']")
private WebElement confirmationMsg;
@FindBy(xpath="//span[text()='Shopping cart']")
private WebElement shoppingCartLink;

public BookDescriptionPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public void setCartBtn() {
	addToCartBtn.click();
}
public void setConfirmationMsg() {
	confirmationMsg.getText();
}
public void setShoppingCartLink() {
	shoppingCartLink.click();
}
}


