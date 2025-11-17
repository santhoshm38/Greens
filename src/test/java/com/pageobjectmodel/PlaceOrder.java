package com.pageobjectmodel;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;
import com.interfaceelements.PlaceOrderInterfaceElements;

public class PlaceOrder extends BaseClass implements PlaceOrderInterfaceElements {	
	@FindBy(xpath = Purchase_xpath)
	private WebElement purchase;
	@FindBy(xpath = Invoice_xpath)
	private List<WebElement> invoice;
	@FindBy(xpath = Button_xpath)
	private WebElement button;
	@FindBy(xpath = Logout_xpath)
	private WebElement logout;
	public PlaceOrder() {
		PageFactory.initElements(driver, this);
	}
	public void PlaceOrder() throws InterruptedException {
		elementClick(purchase);
		Thread.sleep(2000);
		for (WebElement a:invoice)
		{
			System.out.println(a.getText());
		}
		takeScreenShot();
		Thread.sleep(2000);
		elementClick(button);
		Thread.sleep(2000);
		elementClick(logout);
	}

}
