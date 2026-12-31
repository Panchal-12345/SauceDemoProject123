package com.SauceDemoProject;

import java.io.IOException;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.Pom_classes.LoginPage;
import com.Pom_classes.ProductPage;
import com.base_class.BaseClass;
import com.utilities.PropertyFileUtility;
import com.utilities.WebDriverUtility;

public class AddProductToCartTest extends BaseClass{
	@Test(groups = "smoke")
	public void addProductToCart() throws IOException {
		
//		// to read data from propertyfile
//		String BROWSER = property.getPropertyFile("browser");
//		String URL = property.getPropertyFile("url");w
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
//		
//		//maximize the window
//				webdriver.maximize(driver);
//				//implicitly wait
//				webdriver.implicitlywait(driver);
//				// navigate to the application
//				driver.get(URL);
//				// locate the username textfield and perform action
//				LoginPage login = new LoginPage(driver);
//				login.getUsername().sendKeys(USERNAME);
//				// locate password textfield and perform action
//				login.getPassword().sendKeys(PASSWORD);
//				// locate login button and click on it
//				login.getLogin().click();
				
				
				
				//Add product to cart
				// identify the product
				ProductPage p = new ProductPage(driver);
				p.getProduct();
				// click on add to cart button
				p.getAddToCartButton().click();
				// identify cart button and clickon it
				p.getCartButton().click();
				//verify the cart product
				try {
			    WebElement CartItem = p.getProduct();
				
			    //System.out.println(CartItem.isDisplayed());
			    if(CartItem.isDisplayed()) {
			    	System.out.println("product is successfully displayed in the cart");
			    }
			    else {
			    	System.out.println("Product is not displayed in the cart");
			    }
			  
				} 
				catch(NoSuchElementException e) {
					System.out.println("Product is not displayed in the cart");
				}

		        // updated code

		        // new updated code
	
	}
}

