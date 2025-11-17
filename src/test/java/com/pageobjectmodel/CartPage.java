package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;
import com.interfaceelements.CartInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class CartPage extends BaseClass implements CartInterfaceElements {
	@FindBy(xpath = Cart_xpath )
	private WebElement cart;
	@FindBy(xpath = Placeorder_xpath )
	private WebElement placeorder;
	@FindBy(xpath = Name_xpath )
	private WebElement name;
	@FindBy(xpath = Country_xpath )
	private WebElement country;
	@FindBy(xpath = City_xpath )
	private WebElement city;
	@FindBy(xpath = Creditcard_xpath )
	private WebElement creditcard;
	@FindBy(xpath = Month_xpath )
	private WebElement month;
	@FindBy(xpath = Year_xpath )
	private WebElement year;
	public CartPage() {
		PageFactory.initElements(driver, this);
	}
	
	public void cart() throws IOException, InterruptedException {
		elementClick(cart);
		Thread.sleep(2000);
		takeScreenShot();
		elementClick(placeorder);
		sendKey(name, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("name"));
		sendKey(country, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("country"));
		sendKey(city, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("city"));
		sendKey(creditcard, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("creditcard"));
		sendKey(month, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("month"));
		sendKey(year, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("year"));	
	}

}
