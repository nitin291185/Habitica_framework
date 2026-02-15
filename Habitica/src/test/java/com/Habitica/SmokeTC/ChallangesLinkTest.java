package com.Habitica.SmokeTC;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.Habitica.ObjectRepository.Help_FAQ_Page;
import com.Habitica.ObjectRepository.WelcomePage;
import com.Habitica.baseClass.BaseClass;

public class ChallangesLinkTest extends BaseClass {
@Test(groups = {"Somke"})
	
	public void ChallangelinkTest()  {
		WelcomePage wp=new WelcomePage(driver);
		wp.getChallangesLink().click();
	
		System.out.println("Challanges link Clicked");
		
	}
@Test(groups = {"Somke"})
public void HelpLinkTest()  {
	WelcomePage wp=new WelcomePage(driver);
	wp.getHelpLink().click();
	
	Help_FAQ_Page  hf=new Help_FAQ_Page(driver);
	hf.getDonateToHabiticaButton().click();

	System.out.println(" Donate To Habitica Button link Clicked");
	
	hf.getHomeButton().click();
}
@Test(groups = {"Somke"})
public void ShopsTabTest() {
	WelcomePage wp=new WelcomePage(driver);
	WebElement shopLink = wp.getShopsLink();
	wlib.mouseMoveToElement(driver, shopLink);
	shopLink.click();
	System.out.println("Shop Link Clicked");
	
}

}
