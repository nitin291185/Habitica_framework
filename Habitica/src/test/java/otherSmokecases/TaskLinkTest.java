package otherSmokecases;

import org.testng.annotations.Test;

import com.Habitica.ObjectRepository.WelcomePage;
import com.Habitica.baseClass.BaseClass;

public class TaskLinkTest extends BaseClass {
	
	@Test
	public void TaskLnkTest() {
		
		WelcomePage wp=new WelcomePage(driver);
		wp.getAddTaskButton().click();
		System.out.println("Add task button clicked");
		
	}

}
