package otherSmokecases;

import org.testng.annotations.Test;

import com.Habitica.ObjectRepository.WelcomePage;
import com.Habitica.WebDriverUtility.WebDriverUtility;
import com.Habitica.baseClass.BaseClass;

public class NotificationIconTest extends BaseClass {
@Test
	
	public void HelpLinkTest() throws Throwable  {
		WelcomePage wp=new WelcomePage(driver);
		WebDriverUtility wlib=new WebDriverUtility();
		wlib.waitForPageToLoad(driver);
		wlib.ElementToBEClickable(driver, wp.getNotification());
		wp.getNotification().click();
	
		System.out.println("Notification Icon Clicked");
		
		
	}
}
