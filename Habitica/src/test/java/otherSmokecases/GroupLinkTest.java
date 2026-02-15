package otherSmokecases;

import org.testng.annotations.Test;

import com.Habitica.ObjectRepository.WelcomePage;
import com.Habitica.baseClass.BaseClass;

public class GroupLinkTest extends BaseClass {
	
	@Test
	
	public void GroupLinkTest() throws Throwable {
		WelcomePage wp=new WelcomePage(driver);
		wp.getGroupLink().click();
	
		System.out.println("Group link Clicked");
	}

}
