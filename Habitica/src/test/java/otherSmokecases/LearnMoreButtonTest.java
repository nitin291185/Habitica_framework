package otherSmokecases;

import org.testng.annotations.Test;

import com.Habitica.ObjectRepository.WelcomePage;
import com.Habitica.WebDriverUtility.WebDriverUtility;
import com.Habitica.baseClass.BaseClass;

public class LearnMoreButtonTest extends BaseClass {
	@Test

	public void HelpLinkTest() {
		WebDriverUtility wlib = new WebDriverUtility();
		wlib.waitForPageToLoad(driver);
		WelcomePage wp = new WelcomePage(driver);
		wp.getUserIcon().click();
		wlib.ElementToBEClickable(driver, wp.getLearnMoreButton());
		wp.getLearnMoreButton().click();
		System.out.println("Learn more button clicked");
	}
}