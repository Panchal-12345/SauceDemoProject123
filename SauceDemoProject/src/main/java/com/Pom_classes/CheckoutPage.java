package com.Pom_classes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage {
	public CheckoutPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="checkout")
	private WebElement CheckoutButton;
	@FindBy(id="first-name")
	private WebElement Firstname;
	@FindBy(id="last-name")
	private WebElement Lastname;
	@FindBy(id="postal-code")
	private WebElement zipcode;
	@FindBy(name="continue")
	private WebElement ContinueButton;
	@FindBy(id="finish")
	private WebElement FinishButton;
	
	
	public WebElement getCheckoutButton() {
		return CheckoutButton;
	}
	public WebElement getFirstname() {
		return Firstname;
	}
	public WebElement getLastname() {
		return Lastname;
	}
	public WebElement getZipcode() {
		return zipcode;
	}
	public WebElement getContinueButton() {
		return ContinueButton;
	}
	public WebElement getFinishButton() {
		return FinishButton;
	}
	
	

}
