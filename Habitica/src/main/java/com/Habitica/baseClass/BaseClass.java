package com.Habitica.baseClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import com.Habitica.ObjectRepository.SignUpPage;
import com.Habitica.ObjectRepository.WelcomePage;
import com.Habitica.WebDriverUtility.JavaUtility;
import com.Habitica.WebDriverUtility.WebDriverUtility;
import com.Habitica.genericUtility.ExcelUtility;
import com.Habitica.genericUtility.FileUtility;
import com.HabiticaApp.listenerutility.threadLocalClass;
import com.comcost.crm.ObjectRepostoryUtility.LoginPage;

public class BaseClass {
	public FileUtility flib = new FileUtility();
	public WebDriverUtility wlib = new WebDriverUtility();
	public JavaUtility jlib=new JavaUtility();
	public ExcelUtility elib = new ExcelUtility();
	WelcomePage wp;
	public static WebDriver driver = null;

	@BeforeSuite(alwaysRun = true)
	public void BeforeSuite() {

	}

	@AfterSuite(alwaysRun = true)
	public void AfterSuite() {

	}

	@Parameters("browser")
	@BeforeClass(alwaysRun = true)
	public void ConfigureBrowser(@Optional("chrome") String browser,ITestContext context) throws Throwable {

		if (browser == null || browser.isEmpty()) {
			browser = flib.getDataFromPropertyFile("browser");
		}

		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else if (browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new ChromeDriver();
		}
		driver = new ChromeDriver();
		threadLocalClass.setDriver(driver); 
		context.setAttribute("driver", driver);
		wlib.Maximize(driver);
	}

	@AfterClass(alwaysRun = true)
	public void AfterClass() {

		driver.quit();
		threadLocalClass.setDriver(null);
	}

	SignUpPage sp;
	LoginPage lp;

	@BeforeMethod(alwaysRun = true)
	
	
	public void BeforeMethod() throws Throwable {

		sp = new SignUpPage(driver);

		String url = System.getProperty("url", flib.getDataFromPropertyFile("url"));
		String username = System.getProperty("username", flib.getDataFromPropertyFile("username"));
		String password = System.getProperty("password", flib.getDataFromPropertyFile("password"));
		driver.get(url);
		wlib.waitForPageToLoad(driver);
		sp.getLoginButton().click();
		com.Habitica.ObjectRepository.LoginPage lp = new com.Habitica.ObjectRepository.LoginPage(driver);
		lp.getUserNameTextField().sendKeys(username);
		lp.getPasswordTextField().sendKeys(password);
		wlib.ElementToBEClickable(driver, lp.getLoginButton());
		lp.getLoginButton().click();

	}

	@AfterMethod(alwaysRun = true)
	
	
	
	public void AfterMethod() {
		
		WelcomePage wp= new WelcomePage(driver);
		wp = new WelcomePage(driver);
		driver.navigate().refresh();
		wlib.ElementToBEClickable(driver, wp.getUserIcon());
		wp.getUserIcon().click();

		wlib.ElementToBEClickable(driver, wp.getLogoutLink());
		wp.getLogoutLink().click();

		System.out.println("Logout done");
		
		

	}
	
}
