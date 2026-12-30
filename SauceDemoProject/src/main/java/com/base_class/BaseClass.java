package com.base_class;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.Pom_classes.LoginPage;
import com.utilities.ExcelFileUtility;
import com.utilities.PropertyFileUtility;
import com.utilities.WebDriverUtility;

public class BaseClass {
	public WebDriver driver = null;
	public PropertyFileUtility property = new PropertyFileUtility();
	public WebDriverUtility webdriver = new WebDriverUtility();
	public ExcelFileUtility excel = new ExcelFileUtility();
	@BeforeSuite(groups="regression")
	public void configBS() {
		Reporter.log("DataBase conectivity",true);
	}
	
	@Parameters("BROWSER")
	@BeforeClass(groups="regression")
	public void configBC(@Optional ("") String browser) throws IOException {
		String BROWSER = browser;
		if(BROWSER.equals("")){
			BROWSER = property.getPropertyFile("browser");
		}
		if(BROWSER.equals("chrome")) { 
			
			
			ChromeOptions options = new ChromeOptions();
		
		
		    Map<String,Object> prefs = new HashMap<>();
		
		    // Disable Chrome Password Manager
			prefs.put("credential_enable_service",false);
			prefs.put("profile.password_manager_enabled", false);
			
			// Disable Password Breach Detection
			prefs.put("profile.password_manager_leak_detection", false);
			
			options.setExperimentalOption("prefs", prefs);
			
			driver = new ChromeDriver(options);
		}
		
		if(BROWSER.equals("edge")) { 
			driver = new EdgeDriver();
		}
		
		if(BROWSER.equals("firefox")) { 
			driver = new FirefoxDriver();
		}
		
		// maximize the window
		webdriver.maximize(driver);
		// implicit wait
	    webdriver.implicitlywait(driver);

	}
	@BeforeMethod(groups="regression")
	public void configBM() throws IOException {

	   // to read data from propertyfile
	   String BROWSER = property.getPropertyFile("browser");
	   String URL = property.getPropertyFile("url");
	   String USERNAME = property.getPropertyFile("username");
	   String PASSWORD = property.getPropertyFile("password");
	
	   driver.get(URL);
	   // locate the username textfield and perform action
	   LoginPage login = new LoginPage(driver);
	   login.getUsername().sendKeys(USERNAME);
	   // locate password textfield and perform action
	   login.getPassword().sendKeys(PASSWORD);
	   // locate login button and click on it
	   login.getLogin().click();
   }
   @AfterMethod(groups="regression")
   public void configAM() {
	   Reporter.log("logout",true);
   }
   @AfterClass(groups="regression")
   public void configAC() {
	   webdriver.CloseTheBrowser(driver);
   }
   @AfterSuite(groups="regression")
   public void configAS() {
		Reporter.log("closing the database",true);
   }
	
}
