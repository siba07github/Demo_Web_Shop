package com.demowebshop.testscripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.demowebshop.generic.BaseClass;
import com.demowebshop.pom.BookDescriptionPage;
import com.demowebshop.pom.BooksListPage;
import com.demowebshop.pom.CheckOutPage;
import com.demowebshop.pom.HomePage;
import com.demowebshop.pom.ShoppingCartPage;
import com.demowebshop.pom.ThankYouPage;
@Listeners(com.demowebshop.generic.ListenerImplementation.class)
public class addToCart extends BaseClass{
	@Test
	public void addToCart() {
	HomePage h=new HomePage(driver);
	h.setBooksLink();
	BooksListPage b=new BooksListPage(driver);
	b.setBookLink();
	BookDescriptionPage d=new BookDescriptionPage(driver);
	d.setCartBtn();
	d.setConfirmationMsg();
	d.setShoppingCartLink();
	ShoppingCartPage s=new ShoppingCartPage(driver);
	boolean res = s.setBookPicture();
	System.out.println(res);
	if (res) {
		System.out.println("element is added to cart");
	} else {
		System.out.println("element is not added to cart");
	}
	s.setCheckOut();
	CheckOutPage cp=new CheckOutPage(driver);
	cp.setCheckOut("4963943");
	ThankYouPage t=new ThankYouPage(driver);
	t.setpage();
}
}
