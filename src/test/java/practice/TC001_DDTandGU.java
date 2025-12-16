package practice;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import genericUtility.Excelfile_Utility;
import genericUtility.Propertyfile_utility;

public class TC001_DDTandGU {

	public static void main(String[] args) throws IOException {

		// To Read Data From Propertyfile
		Propertyfile_utility putil = new Propertyfile_utility();
		String BROWSER = putil.toReadDataFromPropertyFile("browser");
		String URL = putil.toReadDataFromPropertyFile("url");
		String UN = putil.toReadDataFromPropertyFile("username");
		String PWD = putil.toReadDataFromPropertyFile("password");

		// To read data from Excel file
		Excelfile_Utility eutil = new Excelfile_Utility();
		String LN = eutil.toReadDataFromExcelfile("Contacts", 1, 2);

		// Step-1 Lunch Browser
		WebDriver driver = null;
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();

		} else if (BROWSER.equals("Firefox")) {
			driver = new FirefoxDriver();
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		// Step-2 Login to Application
		driver.get(URL);
		driver.findElement(By.name("user_name")).sendKeys(UN);
		driver.findElement(By.name("user_password")).sendKeys(PWD);
		driver.findElement(By.id("submitButton")).click();

		// Step-3 navigate to contacts link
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
		Actions action = new Actions(driver);
		action.moveToElement(logout).perform();
		driver.findElement(By.linkText("Sign Out")).click();

		// Step-8 close browser
		driver.quit();

	}

}
