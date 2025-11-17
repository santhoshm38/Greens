package com.runner;

import java.io.IOException;

import com.base.BaseClass;
import com.pageobjectmanager.PageObjectManager;

public class DemoTest extends BaseClass{
	 public static void main(String[] args) throws IOException, InterruptedException {
		 launchBrowser(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("browser"));
		 getUrl(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("url"));
	     PageObjectManager.getPageObjectManager().getLoginPage().validLogin();
	     PageObjectManager.getPageObjectManager().getBrowseProducts().browseProduct();
	     PageObjectManager.getPageObjectManager().getCartPage().cart();
	     PageObjectManager.getPageObjectManager().getPlaceOrder().PlaceOrder();
	   }

}
