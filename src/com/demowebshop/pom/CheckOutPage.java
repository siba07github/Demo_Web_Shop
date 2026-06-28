package com.demowebshop.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CheckOutPage {
	@FindBy(id = "billing-address-select")
    private WebElement billingAddressDropdown;

    @FindBy(xpath = "//*[@onclick='Billing.save()']")
    private WebElement billingContinueBtn;

    @FindBy(xpath = "//*[@onclick='Shipping.save()']")
    private WebElement shippingContinueBtn;

    @FindBy(xpath = "//*[@onclick='ShippingMethod.save()']")
    private WebElement shippingMethodContinueBtn;

    @FindBy(id = "paymentmethod_0")
    private WebElement cashOnDeliveryRadioBtn;

    @FindBy(xpath = "//*[@onclick='PaymentMethod.save()']")
    private WebElement paymentMethodContinueBtn;

    @FindBy(xpath = "//*[text()='You will pay by COD']")
    private WebElement codMessage;

    @FindBy(xpath = "//*[@onclick='PaymentInfo.save()']")
    private WebElement paymentInfoContinueBtn;

    @FindBy(xpath = "//*[@onclick='ConfirmOrder.save()']")
    private WebElement confirmOrderBtn;

public CheckOutPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public void setCheckOut(String value) {
	Select s=new Select(billingAddressDropdown);
	s.selectByValue(value);
	billingContinueBtn.click();
	shippingContinueBtn.click();
	shippingMethodContinueBtn.click();
	cashOnDeliveryRadioBtn.click();
	paymentMethodContinueBtn.click();
	codMessage.getText();
	paymentInfoContinueBtn.click();
	confirmOrderBtn.click();
	
	
	
	
	
	
	
	
	
	
}
}
