package com.Habitica.EndToEndTC;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.Habitica.ObjectRepository.WelcomePage;
import com.Habitica.WebDriverUtility.utilityclassobject;
import com.Habitica.baseClass.BaseClass;
import com.aventstack.extentreports.Status;
@Listeners(com.Habitica.ListenerClassUtility.ListenerUtilityImplimentation.class)
public class DeleteHabitTest extends BaseClass {

	@Test(groups = {"Regression","Integration"})
	public void DeleteADailyTest() throws Throwable {

		wlib.waitForPageToLoad(driver);
		WelcomePage wp = new WelcomePage(driver);
		int rn = jlib.RandomNumber();
		utilityclassobject.gettest().log(Status.INFO, "Home page displayed");
		utilityclassobject.gettest().log(Status.INFO, "Read the data from excel");
		String data = elib.getDataFromExcel("DataSheet", 0, 0) + rn;
		
		wp.getAddaDailtTextField().sendKeys(data, Keys.ENTER);
		wp.getSearchTextField().sendKeys(data);
		wp.getDailiesLink().click();
		WebElement kebab = driver.findElement(By.xpath(
				"//h2[contains(text(),' Dailies ')]/ancestor::div[@class='tasks-column col-lg-3 col-md-6 daily']/descendant::p[contains(text(),'"
						+ data
						+ "')]/ancestor::div[@class='d-flex justify-content-between']/descendant::div[@class=\"habitica-menu-dropdown-toggle\"]"));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", kebab);
		wlib.WaitAndClick(driver, kebab);
		WebElement deleteoption = driver.findElement(By.xpath("//span[normalize-space()='Delete']"));
		System.out.println(deleteoption.getText());
		wlib.ElementToBEClickable(driver, deleteoption);
		deleteoption.click();
		wlib.switchToAlertAndAccept(driver);
		System.out.println("Dailies task deleted");

	}

	@Test(groups = {"Regression","Integration"})

	public void CostumeChangeVerification() throws Throwable {

		wlib.waitForPageToLoad(driver);
		WelcomePage wp = new WelcomePage(driver);

		String beforeShirtClass = null;
		String afterShirtClass = null;

		// BEFORE changing shirt
		List<WebElement> earlierShirtColour = driver.findElements(By.xpath("//div[@class='character-sprites']/span"));

		for (WebElement shirtColour : earlierShirtColour) {
			String attributes = shirtColour.getAttribute("class");

			if (attributes != null && attributes.contains("broad_shirt")) {
				beforeShirtClass = attributes;
				System.out.println("Before shirt class: " + beforeShirtClass);
				break;
			}
		}

		// Change shirt color
		wp.getUserIcon().click();
		wp.getCustomizeAvatarLink().click();
		wp.getShirt().click();
		wp.getBlueShirt().click();
		wp.getCancelButton().click();
		wp.getUserIcon().click();
		wp.getCustomizeAvatarLink().click();
		wp.getShirt().click();
		wp.getYellowShirt().click();
		wp.getCancelButton().click();

		driver.navigate().refresh();

		// AFTER changing shirt
		List<WebElement> afterShirtColour = driver.findElements(By.xpath("//div[@class='character-sprites']/span"));

		for (WebElement afterShirt : afterShirtColour) {
			String afterAttributes = afterShirt.getAttribute("class");

			if (afterAttributes != null && afterAttributes.contains("broad_shirt")) {
				afterShirtClass = afterAttributes;
				System.out.println("After shirt class: " + afterShirtClass);
				break;
			}
		}

		Assert.assertNotEquals(beforeShirtClass, afterShirtClass, "Shirt color did NOT change on the avatar");
	}

	@Test(groups = {"Regression","Integration"})
	public void SetTaskOrder() throws Throwable {

		wlib.waitForPageToLoad(driver);
		WelcomePage wp = new WelcomePage(driver);
		int rn = jlib.RandomNumber();
		String data = elib.getDataFromExcel("DataSheet", 0, 0) + rn;
		wp.getAddAHabitTextField().sendKeys(data, Keys.ENTER);

		String data1 = elib.getDataFromExcel("DataSheet", 1, 0) + rn;
		wp.getAddAHabitTextField().sendKeys(data1, Keys.ENTER);

		String data2 = elib.getDataFromExcel("DataSheet", 2, 0) + rn;
		wp.getAddAHabitTextField().sendKeys(data2, Keys.ENTER);
		Thread.sleep(2000);
		WebElement ThirdtaskKebab = driver.findElement(By.xpath(
				"//h2[contains(text(),' Habits ')]/ancestor::div[@class='tasks-column col-lg-3 col-md-6 habit']/descendant::p[contains(text(),'"
						+ data
						+ "')]/ancestor::div[@class='task-clickable-area pt-1 pl-75 pb-0']/descendant::div[@class='habitica-menu-dropdown-toggle']"));
		ThirdtaskKebab.click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("(//div[@class='dropdown-menu'])[3]/descendant::span[contains(text(),'To top')]"))
				.click();
		WebElement secondtaskKebab = driver.findElement(By.xpath(
				"//h2[contains(text(),' Habits ')]/ancestor::div[@class='tasks-column col-lg-3 col-md-6 habit']/descendant::p[contains(text(),'"
						+ data1
						+ "')]/ancestor::div[@class='task-clickable-area pt-1 pl-75 pb-0']/descendant::div[@class='habitica-menu-dropdown-toggle']"));
		secondtaskKebab.click();
		Thread.sleep(2000);
		driver.findElement(
				By.xpath("(//div[@class='dropdown-menu'])[3]/descendant::span[contains(text(),'To bottom')]")).click();
		
		WebElement thirdtaskKebab = driver.findElement(By.xpath(
				"//h2[@class='column-title']/ancestor::div[@class='tasks-column col-lg-3 col-md-6 habit']/descendant::p[contains(text(),'"+data2+"')]/ancestor::div[@class='task-clickable-area pt-1 pl-75 pb-0']/descendant::div[@class='habitica-menu-dropdown-toggle']"));
		thirdtaskKebab.click();
		Thread.sleep(2000);
		driver.findElement(
				By.xpath("((//div[@class=\"dropdown-menu\"])[2]/descendant::div[@class='dropdown-item'])[3]")).click();
		
		wlib.switchToAlertAndAccept(driver);


	}
}
