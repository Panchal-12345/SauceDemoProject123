package com.Pom_classes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
	public CartPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//div[text()='Sauce Labs Backpack']")
	private WebElement CartProduct;
	//@FindBy(xpath="//button[text()='Remove']")
	@FindBy(id="remove-sauce-labs-backpack")
	private WebElement RemoveButton;
	@FindBy(xpath="//a[@aria-label='Cart, empty']")
	private WebElement EmptyCart;
	@FindBy(id="checkout")
	private WebElement CheckoutButton;
	
	
	public WebElement getCartProduct() {
		return CartProduct;
	}
	public WebElement getRemoveButton() {
		return RemoveButton;
	}
	public WebElement getEmptyCart() {
		return EmptyCart;
	}
	public WebElement getCheckoutButton() {
		return CheckoutButton;
	}
	
	
	
	

}
