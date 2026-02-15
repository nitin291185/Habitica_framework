package com.Habitica.IntegrationTC;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.Habitica.ObjectRepository.Challange_JoinChallangePage;
import com.Habitica.ObjectRepository.Challanges_DiscoverChallangesPage;
import com.Habitica.ObjectRepository.Challanges_MyChallangesPage;
import com.Habitica.ObjectRepository.CreateHabitPopUp;
import com.Habitica.ObjectRepository.WelcomePage;
import com.Habitica.baseClass.BaseClass;

public class ChallangesTest extends BaseClass {
	WebElement Habits;
	@Test(groups = {"Regression","Integration"})
	
	public void AddaChallangesTest() throws Throwable {
		wlib.waitForPageToLoad(driver);
		WelcomePage wp = new WelcomePage(driver);
		wp.getChallangesLink().click();
		Challanges_DiscoverChallangesPage discoverChallange = new Challanges_DiscoverChallangesPage(driver);
		discoverChallange.getDiscoverChallangesPage().click();
		wlib.waitForPageToLoad(driver);
		discoverChallange.getChallangesByKalista().click();
		String Challangetext = discoverChallange.getChallangesByKalista().getText();
		System.out.println(Challangetext);
		Challange_JoinChallangePage joinChallange = new Challange_JoinChallangePage(driver);
		List<WebElement> elements = joinChallange.getJoinChallangeElements();
		int noOfHabits = elements.size();
		System.out.println(noOfHabits);
		for (WebElement Habits : elements) {
			String HabitsText = Habits.getText();
			System.out.println(HabitsText);
		}
		driver.navigate().refresh();
		wlib.waitForPageToLoad(driver);
		//wlib.waitForElementPresent(driver, Habits);
		joinChallange.getJoinChallangeButton().click();
		Challanges_MyChallangesPage mychallange = new Challanges_MyChallangesPage(driver);
		mychallange.getMychallangesLink().click();

		List<WebElement> headertext = mychallange.getHeaderText();
		for (WebElement text : headertext) {
			String textofheader = text.getText();
			SoftAssert sa = new SoftAssert();
			sa.assertEquals(textofheader, Challangetext);
			sa.assertAll();
		}

	}

	@Test(groups = {"Regression","Integration"})
	public void AddTaskTest() throws Throwable {
		wlib.waitForPageToLoad(driver);
		WelcomePage wp = new WelcomePage(driver);
		wp.getAddTaskButton().click();
		wp.getHabitOption().click();
		CreateHabitPopUp popup = new CreateHabitPopUp(driver);
		int rn = jlib.RandomNumber();
		String data = elib.getDataFromExcel("DataSheet", 0, 0) + rn;
		popup.getHabitTextField().sendKeys(data);
		popup.getCreateButton().click();
		String blockText = wp.getHabitBlock().getText();
		
		SoftAssert sa = new SoftAssert();

		sa.assertTrue(blockText.contains("Habits"), "Expected word '" + "Habits" + "' was NOT found in the string");
		sa.assertAll();

		wp.getSearchTextField().sendKeys(data, Keys.ENTER);

		WebElement element = driver.findElement(By.xpath("//h3[@class='task-title markdown']/p[contains(text(), '" + data + "')]"));
		wlib.waitForElementPresent(driver, element);
		String data1 = element.getText();
		System.out.println(data1);
		sa.assertEquals(data, data1);
		sa.assertAll();
	}
	
	
	@Test(groups = {"Regression","Integration"})
	public void AddaToDo() throws Throwable {
		wlib.waitForPageToLoad(driver);
		WelcomePage wp = new WelcomePage(driver);
		int rn = jlib.RandomNumber();
		String data = elib.getDataFromExcel("DataSheet", 0, 0) + rn;
		wp.getAddaToDoTextField().sendKeys(data,Keys.ENTER);
		wp.getActiveLink().click();
		wp.getSearchTextField().sendKeys(data, Keys.ENTER);
		Thread.sleep(3000);
		wp.getToDoSelectCheckBox().click();
		wp.getCompleteLink().click();
		WebElement element = driver.findElement(By.xpath("//h3[@class='task-title markdown']/p[contains(text(), '" + data + "')]"));
		wlib.waitForElementPresent(driver, element);
		String data1 = element.getText();
		SoftAssert sa = new SoftAssert();
		sa.assertEquals(data, data1);
		sa.assertAll();
	}

}
