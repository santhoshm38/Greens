package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;
import com.interfaceelements.LoginPageInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class LoginPage extends BaseClass implements LoginPageInterfaceElements {
	@FindBy(id = login_id)
	private WebElement login;
	@FindBy(id = username_id)
	private WebElement username;
	@FindBy(xpath = password_xpath)
	private WebElement password;
	@FindBy(xpath = signin_xpath)
	private WebElement signin;
	@FindBy(id = title_id)
	private WebElement title;

	public LoginPage() {
		PageFactory.initElements(driver, this);
	}

	public void validLogin() throws IOException, InterruptedException {
		elementClick(login);
		waitImplicit(10);
		sendKey(username, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("username"));
		sendKey(password, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("password"));
		elementClick(signin);
		Thread.sleep(3000);
		takeScreenShot();
	}

}
