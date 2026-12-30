package com.SauceDemoProject;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.Pom_classes.CartPage;
import com.Pom_classes.LoginPage;
import com.Pom_classes.ProductPage;
import com.base_class.BaseClass;
import com.utilities.PropertyFileUtility;
import com.utilities.WebDriverUtility;

public class RemoveProductFromCartTest extends BaseClass{
	@Test(groups="regression")
	public void removeProductFromCart() throws IOException, InterruptedException {
//		// TODO Auto-generated method stub
//		PropertyFileUtility property = new PropertyFileUtility();
//		WebDriverUtility webdriver = new WebDriverUtility();
//		
//		
//		
//		//read data from propertyfile
//		String BROWSER = property.getPropertyFile("browser");
//		String URL = property.getPropertyFile("url");
//		String USERNAME = property.getPropertyFile("username");
//		String PASSWORD = property.getPropertyFile("password");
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
		 //remove product from cart
		// identify the product present on cart and click on remove button
		CartPage cp = new CartPage(driver);
		
		cp.getRemoveButton().click();
		// check the product remove or not
		if(cp.getEmptyCart().isDisplayed()) {
			System.out.println("product remove successfully from the shopping cart");
		}
		else {
			System.out.println("product not remove successfully from the shopping cart");
		}
//		Thread.sleep(3000);
//		driver.quit();
		
		

	}

}
