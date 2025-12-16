package practice;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import elementRepository.Continfopage;
import elementRepository.Createcontactpage;
import elementRepository.Homepage;
import elementRepository.Login_Page;
import elementRepository.contactspage;
import genericUtility.Excelfile_Utility;
import genericUtility.Propertyfile_utility;
import genericUtility.WebdriverUtility;

public class Demo_scriptPom {

	public static void main(String[] args) throws IOException {

		Propertyfile_utility putil = new Propertyfile_utility();
		Excelfile_Utility eutil = new Excelfile_Utility();
		WebdriverUtility wutil = new WebdriverUtility();

		// Read data from propertyfile
		String URL = putil.toReadDataFromPropertyFile("url");
		String BROWSER = putil.toReadDataFromPropertyFile("browser");
		String UN = putil.toReadDataFromPropertyFile("username");
		String PWD = putil.toReadDataFromPropertyFile("password");

		// Read data from Excel file
		String LN = eutil.toReadDataFromExcelfile("Contacts", 1, 2);

		// Step-1 Lunch Browser
		WebDriver driver = null;
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		}

		wutil.toMaximize(driver);
		wutil.waitforElement(driver);
		driver.get(URL);

		// Step-2 Login to Application
		Login_Page lp = new Login_Page(driver);
		lp.getUsernameTextField().sendKeys(UN);
		lp.getPasswordtextfield().sendKeys(PWD);
		lp.getLoginbutton().click();

		// Step-3 navigate to contacts link
		Homepage hp = new Homepage(driver);
		hp.getContactlink().click();

		// Step-4 click on create contact lookup image
		contactspage cp = new contactspage(driver);
		cp.getCreatecontactlink().click();

		// Step-5 create contact with mandatory field
		Createcontactpage ccp = new Createcontactpage(driver);
		ccp.getLastnametextfield().sendKeys(LN);

		// Step-6 Save and verify
		ccp.getSavebutton().click();
		Continfopage cip = new Continfopage(driver);
		String lastname = cip.getHeaderelement().getText();
		if (lastname.contains(LN)) {
			System.out.println(lastname + "-------Passed");
		} else {
			System.out.println(lastname + "-------Failed");
		}

		// Step-7 Logout of Application
		wutil.toMouseHover(driver, hp.getLogout());
		hp.getSignout().click();

		// Step-8 close browser
		driver.quit();

	}

}
