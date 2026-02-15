package com.Habitica.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SignUpPage {
	WebDriver driver;
	@FindBy(xpath="//a[text()=' Log In ']")
	private WebElement loginButton;
	
	
	public WebElement getLoginButton() {
		return loginButton;
	}
@FindBy(xpath="//a[text()='Get Started']")
private WebElement GetStartedLink;

	public SignUpPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	public WebElement getGetStartedLink() {
		return GetStartedLink;
	}
	
	
	
	
	

}
