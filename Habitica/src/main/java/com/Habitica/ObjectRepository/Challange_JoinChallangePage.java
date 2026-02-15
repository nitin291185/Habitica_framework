package com.Habitica.ObjectRepository;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Habitica.baseClass.BaseClass;

public class Challange_JoinChallangePage extends BaseClass {
	
	WebDriver driver;
	
	public List<WebElement> getJoinChallangeElements() {
		return JoinChallangeElements;
	}


	@FindBy(xpath="//div[@class='task-content no-right-border']/descendant::h3")
	private List<WebElement> JoinChallangeElements;
	
	public WebElement getJoinChallangeButton() {
		return JoinChallangeButton;
	}


	@FindBy(xpath="//button[contains(text(),'Join')]")
	private WebElement JoinChallangeButton;

	public Challange_JoinChallangePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	}
	

