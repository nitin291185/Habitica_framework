package otherSmokecases;

import org.testng.annotations.Test;

import com.Habitica.ObjectRepository.WelcomePage;
import com.Habitica.baseClass.BaseClass;

public class TagsDropdownTest extends BaseClass {
	
	@Test
	
	public void TagsDropdownTest() {
		
		WelcomePage wp=new WelcomePage(driver);
		wp.getTagsDropdown().click();
		System.out.println("tags dropdown clicked");
		
		
	}

}
