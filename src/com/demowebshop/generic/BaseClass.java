package com.demowebshop.generic;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.demowebshop.pom.DashBoardPage;
import com.demowebshop.pom.HomePage;
import com.demowebshop.pom.LoginPage;

public class BaseClass {

	public static WebDriver driver;
	public FileLIbrary f=new FileLIbrary();
	@BeforeTest
	public void openBrowser() throws IOException {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		String url = f.ReadFromPropertyFile("url");
		driver.get(url);
		
 }
	@BeforeMethod
	public void login() throws IOException {
		DashBoardPage d=new DashBoardPage(driver);
		d.setLoginLink();
		LoginPage l=new LoginPage(driver);
		String email = f.ReadFromPropertyFile("email");
		String pwd = f.ReadFromPropertyFile("password");
		l.setLoginpage(email,pwd);
		l.setLoginBtn();
 }
	@AfterMethod
	public void logout() {
		HomePage h=new HomePage(driver);
		h.setLogoutLink();
	}
	
	@AfterTest
	public void closeBrowser() {
		driver.quit();
	}
}
