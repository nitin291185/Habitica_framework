package otherSmokecases;

import org.testng.annotations.Test;

import com.Habitica.ObjectRepository.WelcomePage;
import com.Habitica.baseClass.BaseClass;

public class InventoryMajorTabTest extends BaseClass {
	
	@Test
	
	public void InventoryTabTest() throws Throwable {
		WelcomePage wp=new WelcomePage(driver);
		wp.getInventoryLink().click();
		System.out.println("Inventory link clicked");
	}

}
