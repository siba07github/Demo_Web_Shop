package com.demowebshop.testscripts;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import com.demowebshop.generic.BaseClass;
import com.demowebshop.pom.AddNewAddressPage;
import com.demowebshop.pom.AddressPAge;
import com.demowebshop.pom.HomePage;
import com.demowebshop.pom.MyAccountPage;

public class changeAddress extends BaseClass {
	@Test
public void changeAddress() throws EncryptedDocumentException, IOException {
	HomePage h=new HomePage(driver);
	h.setMyAccLink();
	MyAccountPage m=new MyAccountPage(driver);
	m.setAddressLink();
	AddressPAge a=new AddressPAge(driver);
	a.setAddressBtn();
	AddNewAddressPage n=new AddNewAddressPage(driver);
	String fname = f.readFromExcelFile("ChangeAddress", 0, 1);
	String lname = f.readFromExcelFile("ChangeAddress", 0, 2);
	String email = f.readFromExcelFile("ChangeAddress", 0, 3);
	String code = f.readFromExcelFile("ChangeAddress", 0, 4);
	String city = f.readFromExcelFile("ChangeAddress", 0, 5);
	String address = f.readFromExcelFile("ChangeAddress", 0, 6);
	String postalCode = f.readFromExcelFile("ChangeAddress", 0, 7);
	String phNo = f.readFromExcelFile("ChangeAddress", 0, 8);
	//n.setNewAddress("siba", "prasad", "siba@gmail.com", "41", "BBSR", "Quarter No 14H", "729910", "8729891878");
	n.setNewAddress(fname, lname, email, code, city, address, postalCode, phNo);
	
}
}