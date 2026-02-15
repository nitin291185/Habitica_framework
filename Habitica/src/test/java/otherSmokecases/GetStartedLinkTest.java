package otherSmokecases;

import org.testng.annotations.Test;

import com.Habitica.ObjectRepository.WelcomePage;
import com.Habitica.WebDriverUtility.WebDriverUtility;
import com.Habitica.baseClass.BaseClass;
import com.Habitica.genericUtility.ExcelUtility;
import com.Habitica.genericUtility.FileUtility;

public class GetStartedLinkTest extends BaseClass {
	
	public FileUtility flib = new FileUtility();
	public WebDriverUtility wlib = new WebDriverUtility();
	public ExcelUtility elib = new ExcelUtility();
	
	
	@Test
	public void GetstartedlinkTest() {
		WelcomePage wp=new WelcomePage(driver);
		wp.getSettingLink().click();
		
	}
	
	
}
