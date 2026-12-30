package com.SauceDemoProject;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.Pom_classes.CheckoutPage;
import com.Pom_classes.LoginPage;
import com.Pom_classes.ProductPage;
import com.base_class.BaseClass;
import com.utilities.ExcelFileUtility;
import com.utilities.PropertyFileUtility;
import com.utilities.WebDriverUtility;

public class CheckoutTest extends BaseClass {
	@Test(groups="smoke")
	public void checkoutTest() throws IOException {
//		// TODO Auto-generated method stub
//		PropertyFileUtility property = new PropertyFileUtility();
//		WebDriverUtility webdriver = new WebDriverUtility();
//		ExcelFileUtility excel = new ExcelFileUtility();
//		
//		
//		
//		//read data from propertyfile
//		String BROWSER = property.getPropertyFile("browser");
//		String URL = property.getPropertyFile("url");
//		String USERNAME = property.getPropertyFile("username");
//		String PASSWORD = property.getPropertyFile("password");
//		
	//to read data from excel
		String FIRSTNAME = excel.toReadDataFromExcel("sheet1", 1, 0);
	    String LASTNAME = excel.toReadDataFromExcel("sheet1", 1, 1);
	    String ZIPCODE = excel.toReadDataFromExcel("sheet1", 1, 2).toString();
//		
//		
//		WebDriver driver = null;
//		if(BROWSER.equals("chrome")) {
//			driver = new ChromeDriver();
//		}
//		if(BROWSER.equals("Edge")) {
//			driver = new EdgeDriver();
//		}
//		if(BROWSER.equals("Firefox")) {
//			driver = new FirefoxDriver();
//		}
//		
//		//maximize the window
//		webdriver.maximize(driver);
//		//implicitlywait
//		webdriver.implicitlywait(driver);
//		//navigate to application
//		driver.get(URL);
//		//locate the username textfield and perform action
//		LoginPage login = new LoginPage(driver);
//		login.getUsername().sendKeys(USERNAME);
//		// locate password textfield and perform action
//		login.getPassword().sendKeys(PASSWORD);
//		// locate login button and click on it
//		login.getLogin().click();
		//Add product to cart
		// identify the product
		ProductPage p = new ProductPage(driver);
		p.getProduct();
		// click on add to cart button and navigate to cart
		p.getAddToCartButton().click();
		// identify cart button and click on it
		p.getCartButton().click();
		// identify the product present on cart and click on Checkout button
		CheckoutPage c = new CheckoutPage(driver);
		c.getCheckoutButton().click();
		// identify the firstname textfield and enter the name
		c.getFirstname().sendKeys(FIRSTNAME);
		// identify the lasstname textfield and enter the name
		c.getLastname().sendKeys(LASTNAME);
		// identify the ZIp code textfield and enter the name
		c.getZipcode().sendKeys(ZIPCODE);
		// identify the continue button and click on button
		c.getContinueButton().click();
		//verify the ceckout details
		if(FIRSTNAME.equals("sandeep") &&
		   LASTNAME.equals("panchal") &&
		   ZIPCODE.equals("457001")) {
		   System.out.println("PASS: checkout details are correct");
		}
		else {
			System.out.println("FAIL: checkout details are incorrect");
		}
		// identify the finish button and click in it
		 c.getFinishButton().click();
	}

}
