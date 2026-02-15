package com.Habitica.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Habitica.baseClass.BaseClass;

public class Challanges_DiscoverChallangesPage extends BaseClass{
	
	@FindBy(xpath="//div[@class='row']/descendant::a[text()=' Discover Challenges ']")
	private WebElement DiscoverChallangesPage;
	
	public WebElement getChallangesByKalista() {
		return ChallangesByKalista;
	}
	@FindBy(xpath="//a[text()=' Kalista ']/ancestor::div[@class='challenge-header']/a")
	private WebElement ChallangesByKalista;
	
	public WebElement getDiscoverChallangesPage() {
		return DiscoverChallangesPage;
	}
	WebDriver driver;
	public Challanges_DiscoverChallangesPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

}
