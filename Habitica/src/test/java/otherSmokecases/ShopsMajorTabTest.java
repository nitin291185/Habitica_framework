package otherSmokecases;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.Habitica.ObjectRepository.WelcomePage;
import com.Habitica.WebDriverUtility.WebDriverUtility;
import com.Habitica.baseClass.BaseClass;

public class ShopsMajorTabTest extends BaseClass{
	
	
	WebDriverUtility wlib=new WebDriverUtility();
	@Test
	public void ShopsTabTest() {
		WelcomePage wp=new WelcomePage(driver);
		WebElement shopLink = wp.getShopsLink();
		wlib.mouseMoveToElement(driver, shopLink);
		shopLink.click();
		System.out.println("Shop Link Clicked");
		
	}

}
