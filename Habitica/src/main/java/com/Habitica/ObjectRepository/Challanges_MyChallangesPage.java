package com.Habitica.ObjectRepository;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Habitica.baseClass.BaseClass;

public class Challanges_MyChallangesPage extends BaseClass{
	
	@FindBy(xpath="//div[@class='row']/descendant::a[text()=' My Challenges ']")
	private WebElement MychallangesLink;
	
	@FindBy(xpath="//div[@class='challenge']/div/a/h3")
	private List<WebElement> HeaderText;
	
	
	public List<WebElement> getHeaderText() {
		return HeaderText;
	}
	public WebElement getMychallangesLink() {
		return MychallangesLink;
	}
	WebDriver driver;
	public Challanges_MyChallangesPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
}
