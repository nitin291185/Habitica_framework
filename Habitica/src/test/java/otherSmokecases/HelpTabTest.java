package otherSmokecases;

import org.testng.annotations.Test;

import com.Habitica.ObjectRepository.WelcomePage;
import com.Habitica.baseClass.BaseClass;

public class HelpTabTest extends BaseClass{
@Test
	
	public void HelpLinkTest()  {
		WelcomePage wp=new WelcomePage(driver);
		wp.getHelpLink().click();
	
		System.out.println("Help link Clicked");
	}
}
