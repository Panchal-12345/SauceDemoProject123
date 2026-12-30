package com.utilities;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
		//maximize the window
		public void maximize(WebDriver driver) {
			driver.manage().window().maximize();
		}
		//implicitly wait
		public void implicitlywait(WebDriver driver) {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
		}
		//Explicit Wait
		public void explicitwait(WebDriver driver,WebElement element) {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(element));
		}
		
		// handling dropdown method
		public void selectByIndex(WebElement element,int index) {
			Select s = new Select(element);
			s.selectByIndex(index);
		}
		public void selecByValue(WebElement element,String value) {
			Select s = new Select(element);
			s.selectByValue(value);
		}
		public void selectbByVisibleText(WebElement element,String text) {
			Select s = new Select(element);
			s.selectByVisibleText(text);
		}
		// swithching to popup
		public void switchToAlertAndAccept(WebDriver driver) {
			driver.switchTo().alert().accept();
		}
		public void switchToAlertAndDismiss(WebDriver driver) {
			driver.switchTo().alert().dismiss();
		}
		public void switchToAlertAndSendData(WebDriver driver,String text) {
			driver.switchTo().alert().sendKeys(text);
		}
		public String sitchToAlertAndGetText(WebDriver driver) {
			String text = driver.switchTo().alert().getText();
			return text;
		}
		// handling mouse actions
		public void mouseHoverOnWebElement(WebDriver driver,WebElement element) {
			Actions act = new Actions(driver);
			act.moveToElement(element).perform();
		}
		public void clickOnWebElement(WebDriver driver,WebElement element) {
			Actions act = new Actions(driver);
			act.moveToElement(element).click().perform();
	    }
		public void doubleClickOnWebElement(WebDriver driver,WebElement element) {
			Actions act = new Actions(driver);
			act.moveToElement(element).doubleClick().perform();
		}
		public void rightClickOnWebElement(WebDriver driver,WebElement element) {
			Actions act = new Actions(driver);
			act.moveToElement(element).contextClick().perform();
		}
		//switching the driver control between the window
		public void switchToWindow(WebDriver driver) {
			String parent = driver.getWindowHandle();
			Set<String> allWindowID = driver.getWindowHandles();
			for(String window:allWindowID) {
				if(!window.equals(parent)) {
					driver.switchTo().window(window);
					break;
				}
			}
			
		
		}
		public void CloseTheBrowser(WebDriver driver) {
			driver.quit();
		}

}
