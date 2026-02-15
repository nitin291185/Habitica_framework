package com.Habitica.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	public WebElement getUserNameTextField() {
		return UserNameTextField;
	}
	@FindBy(xpath="//input[@id='usernameInput']")
	private WebElement UserNameTextField;
	
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//input[@id='passwordInput']")
	private WebElement passwordTextField;
	
	
	public WebElement getPasswordTextField() {
		return passwordTextField;
	}


	public WebElement getLoginButton() {
		return loginButton;
	}
	@FindBy(xpath="//button[@type='submit']")
	private WebElement loginButton;
	
		
	}

	
	
	

