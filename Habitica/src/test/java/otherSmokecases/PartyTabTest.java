package otherSmokecases;

import org.testng.annotations.Test;

import com.Habitica.ObjectRepository.WelcomePage;
import com.Habitica.baseClass.BaseClass;

public class PartyTabTest extends BaseClass {
@Test

public void PartyLinkTest() {
	
	WelcomePage wp=new WelcomePage(driver);
	wp.getPartyLink().click();
	System.out.println("Party Link Clicked");
	
}
}
