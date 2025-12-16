package genericUtility;

import java.io.IOException;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import elementRepository.Homepage;
import elementRepository.Login_Page;

public class BaseClass {
	
	Propertyfile_utility putil = new Propertyfile_utility();
	Excelfile_Utility eutil = new Excelfile_Utility();
	WebdriverUtility wutil = new WebdriverUtility();
	public WebDriver driver = null;
	public static WebDriver sDriver;//listners
	
	@BeforeSuite(groups = {"smoke","Regression"})
	public void beforeSuitConfig() {
		System.out.println("---DataBase Connection Established---");
	}
	
	//@Parameters("browser")
	//@BeforeTest
	@BeforeClass(groups = {"smoke","Regression"})
	public void beforeClassConfig(/* String Browser */) throws IOException {
		String Browser = putil.toReadDataFromPropertyFile("browser");
		String URL = putil.toReadDataFromPropertyFile("url");
		
		if(Browser.equals("chrome")) {
			driver = new ChromeDriver();
		}else if(Browser.equals("edge")) {
			driver = new EdgeDriver();
		}else if (Browser.equals("firefox")) {
			driver = new FirefoxDriver();
		}
		sDriver=driver;//listners
		System.out.println("Browser got lunched sucessfully");
		
		wutil.toMaximize(driver);
		System.out.println("Browser got Maximized");
		wutil.waitforElement(driver);
		driver.get(URL);
	}
	
	
	@BeforeMethod(groups = {"smoke","Regression"})
	public void beforeMethodConfig() throws IOException {
		String UN = putil.toReadDataFromPropertyFile("username");
		String PWD = putil.toReadDataFromPropertyFile("password");
		
		Login_Page lp = new Login_Page(driver);
		lp.getUsernameTextField().sendKeys(UN);
		lp.getPasswordtextfield().sendKeys(PWD);
		lp.getLoginbutton().click();
		System.out.println("Logged in to VTiger Sucessfully");
	}
	
	@AfterMethod(groups = {"smoke","Regression"})
	public void afterMethodConfig() {
		Homepage hp = new Homepage(driver);
		wutil.toMouseHover(driver, hp.getLogout());
		hp.getSignout().click();
		
		System.out.println("Logged out from VTiger sucessfully");
	}
	
	@AfterClass(groups = {"smoke","Regression"})
	public void afterClassConfig() {
		System.out.println("Browser got closed Sucessfully");
		driver.quit();
	}
	
	@AfterSuite(groups = {"smoke","Regression"})
	public void afterSuiteConfig() {
		System.out.println("---DataBase Connection Disconnected---");
	}
	

}
