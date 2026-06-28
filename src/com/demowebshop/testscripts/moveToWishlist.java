package com.demowebshop.testscripts;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.demowebshop.generic.BaseClass;
import com.demowebshop.pom.GiftCardsDescriptionPage;
import com.demowebshop.pom.GiftCardsPage;
import com.demowebshop.pom.HomePage;
import com.demowebshop.pom.WishListPage;

public class moveToWishlist extends BaseClass{
	@Test
public void wishList() throws EncryptedDocumentException, IOException {
	String recName = f.readFromExcelFile("TestScripts", 1, 1);
	String recEmail = f.readFromExcelFile("TestScripts", 1, 2);
	String msg = f.readFromExcelFile("TestScripts", 1, 3);
	String expectedMessage = f.readFromExcelFile("TestScripts", 1, 4);
	HomePage h=new HomePage(driver);
	h.setGiftCards();
	GiftCardsPage g=new GiftCardsPage(driver);
	g.setFirstProductImage();
	GiftCardsDescriptionPage d=new GiftCardsDescriptionPage(driver);
	d.getRecipientName().sendKeys(recName);
	d.getRecipientEmail().sendKeys(recEmail);
	d.getMessageBox().sendKeys(msg);
	d.getAddToWishlistButton().click();
	String Actualmessage = d.getSuccessMessage();
	System.out.println(Actualmessage);
	SoftAssert s=new SoftAssert();
	s.assertEquals(expectedMessage, Actualmessage);
	//System.out.println(message);
	JavascriptExecutor js=(JavascriptExecutor) driver;
	js.executeScript("window.scrollTo(0,-100)");
	d.getWishlistLink().click();
	WishListPage w=new WishListPage(driver);
	boolean res = w.getProductPicture();
	Assert.assertTrue(res);
	s.assertAll();

}
}
