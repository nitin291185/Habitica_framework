package otherSmokecases;

import org.testng.annotations.Test;

import com.Habitica.ObjectRepository.Help_FAQ_Page;
import com.Habitica.ObjectRepository.WelcomePage;
import com.Habitica.baseClass.BaseClass;

public class DonateToHabiticaButtonTest extends BaseClass {
@Test
	
	public void HelpLinkTest()  {
		WelcomePage wp=new WelcomePage(driver);
		wp.getHelpLink().click();
		
		Help_FAQ_Page  hf=new Help_FAQ_Page(driver);
		hf.getDonateToHabiticaButton().click();
	
		System.out.println(" Donate To Habitica Button link Clicked");
		
		hf.getHomeButton().click();
	}
}
