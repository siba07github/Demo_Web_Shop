package com.demowebshop.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BooksListPage {
@FindBy(xpath="//div[@class='product-item']//img[@alt='Picture of Fiction']")
private WebElement fictionBookLink;

public BooksListPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public void setBookLink() {
	fictionBookLink.click();
}
}
