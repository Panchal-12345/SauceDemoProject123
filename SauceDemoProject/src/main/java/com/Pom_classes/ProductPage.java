package com.Pom_classes;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
	public ProductPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="//div[text()='Sauce Labs Backpack']")
	private WebElement item;
	@FindBy(className="product_sort_container")
	private WebElement sorting;
	@FindBy(className="inventory_item_name")
	private List<WebElement> allnames;
	@FindBy(name="add-to-cart-sauce-labs-backpack")
	private WebElement AddToCartButton;
	@FindBy(className="shopping_cart_link")
	private WebElement CartButton;
	
	public WebElement getProduct() {
		return item;
	}
	public WebElement getSorting() {
		return sorting;
	}
	public List<WebElement> getAllnames() {
		return allnames;
	}
	public WebElement getAddToCartButton() {
		return AddToCartButton;
	}
	public WebElement getCartButton() {
		return CartButton;
	}
	
	
	

}

