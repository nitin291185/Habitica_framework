package com.Habitica.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateHabitPopUp {

	@FindBy(xpath="//input[@placeholder='Add a title']")
	private WebElement HabitTextField;
	
	public WebElement getHabitTextField() {
		return HabitTextField;
	}
	public WebElement getCreateButton() {
		return CreateButton;
	}
	@FindBy(xpath="//div[contains(text(),'Create')]")
	private WebElement CreateButton;
	
	
	WebDriver driver;
	public CreateHabitPopUp(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
}
