package practice;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import genericUtility.Excelfile_Utility;
import genericUtility.Propertyfile_utility;
import genericUtility.WebdriverUtility;

public class Demoscript_withDDTandGU {

	public static void main(String[] args) throws IOException {

		Propertyfile_utility putil = new Propertyfile_utility();
		Excelfile_Utility eutil = new Excelfile_Utility();
		WebdriverUtility wutil = new WebdriverUtility();

		// To read data from propertyfile
		String URL = putil.toReadDataFromPropertyFile("url");
		String BROWSER = putil.toReadDataFromPropertyFile("browser");
		String UN = putil.toReadDataFromPropertyFile("username");
		String PWD = putil.toReadDataFromPropertyFile("password");

		// To read data from Excel file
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

		// Step-2 Login to application with valid credential
		driver.get(URL);
		driver.findElement(By.name("user_name")).sendKeys(UN);
		driver.findElement(By.name("user_password")).sendKeys(PWD);
		driver.findElement(By.id("submitButton")).click();

		// Step-3 navigate to
		driver.findElement(By.linkText("Contacts")).click();

		// Step-4 click on create contact lookup image
		driver.findElement(By.xpath("//img[@alt='Create Contact...']")).click();

		// Step-5 create contact with mandatory field
		driver.findElement(By.name("lastname")).sendKeys(LN);

		// Step-6 Save and verify
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		String lastname = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if (lastname.contains(LN)) {
			System.out.println(lastname + "------passed");

		} else {
			System.out.println(lastname + "------failed");
		}

		// Step-7 Logout of Application
		WebElement logout = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
		wutil.toMouseHover(driver, logout);
		driver.findElement(By.linkText("Sign Out")).click();

		// Step-8 close browser
		driver.quit();

	}

}
