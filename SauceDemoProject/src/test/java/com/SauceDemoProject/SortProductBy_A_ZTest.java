package com.SauceDemoProject;

import java.io.IOException;
import java.util.List;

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

public class SortProductBy_A_ZTest extends BaseClass{
	@Test(groups="regression")
	public void sortProductBy_A_Z() throws IOException {
//    // TODO Auto-generated method stub
//	PropertyFileUtility property = new PropertyFileUtility();
//	WebDriverUtility webdriver = new WebDriverUtility();
//	
//	
//	
//	//read data from propertyfile
//	String BROWSER = property.getPropertyFile("browser");
//	String URL = property.getPropertyFile("url");
//	String USERNAME = property.getPropertyFile("username");
//	String PASSWORD = property.getPropertyFile("password");
//	
//	WebDriver driver = null;
//	if(BROWSER.equals("chrome")) {
//		driver = new ChromeDriver();
//	}
//	if(BROWSER.equals("Edge")) {
//		driver = new EdgeDriver();
//	}
//	if(BROWSER.equals("Firefox")) {
//		driver = new FirefoxDriver();
//	}
//	
//	//maximize the window
//	webdriver.maximize(driver);
//	//implicitlywait
//	webdriver.implicitlywait(driver);
//	//navigate to application
//	driver.get(URL);
//	//locate the username textfield and perform action
//	LoginPage login = new LoginPage(driver);
//	login.getUsername().sendKeys(USERNAME);
//	// locate password textfield and perform action
//	login.getPassword().sendKeys(PASSWORD);
//	// locate login button and click on it
//	login.getLogin().click();
	// locate the Sorting dropdown button
	ProductPage p = new ProductPage(driver);
	p.getSorting().click();
	// identify the (Z-A) dropdown option and click on it
	//call select method
	webdriver.selectByIndex(p.getSorting(), 1);
	//Verify
	List<WebElement> allnames = p.getAllnames();
	for(WebElement ele : allnames) {
		System.out.println(ele.getText());
	}
	// close window
	driver.quit();
	
	

	
	}
}
