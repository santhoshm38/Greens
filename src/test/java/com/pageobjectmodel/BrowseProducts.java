package com.pageobjectmodel;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;
import com.interfaceelements.BrowseProductsInterfaceElements;

public class BrowseProducts extends BaseClass implements BrowseProductsInterfaceElements{	
	@FindBy(xpath = Lap_xpath)
	private WebElement laptop;
	
	@FindBy(xpath = Product_xpath)
	private WebElement product;
	
	@FindBy(linkText = Add_to_cart_linktext)
	private WebElement addtocart;
	
	public BrowseProducts() {
		PageFactory.initElements(driver, this);
	}
	
	public void browseProduct() throws InterruptedException {
		Thread.sleep(2000);
		elementClick(laptop);
		Thread.sleep(2000);
		elementClick(product);
		Thread.sleep(2000);
		elementClick(addtocart);
		Thread.sleep(2000);
		handleAlert(null, "ok");
	}

}
