package com.demowebshop.pom;

import java.awt.print.PageFormat;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
@FindBy(xpath="//div[@class='header-menu']/descendant::a[contains(text(),'Gift')]")
private WebElement giftCardsLink;
@FindBy(xpath="//*[text()='Log out']")
private WebElement logoutLink;
@FindBy(xpath="//a[text()='My account']")
private WebElement myAccountLink;
@FindBy(xpath="//div[@class='header-menu']/descendant::a[contains(text(),'Books')]")
private WebElement booksLink;

public HomePage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}


public void setBooksLink() {
	booksLink.click();
}

public void setGiftCards() {
	giftCardsLink.click();
}

public void setLogoutLink() {
	logoutLink.click();
}

public void setMyAccLink() {
	myAccountLink.click();
}
}
