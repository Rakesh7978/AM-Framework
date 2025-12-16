package practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class DemoscriptwithDDT {

	public static void main(String[] args) throws IOException {

		// Read Data From property File
		FileInputStream pfis = new FileInputStream(".\\src\\test\\resources\\CommonData.properties");
		Properties prop = new Properties();
		prop.load(pfis);
		String BROWSER = prop.getProperty("browser");
		String URL = prop.getProperty("url");
		String UN = prop.getProperty("username");
		String PWD = prop.getProperty("password");

		// Read Data From Excel file
		FileInputStream efis = new FileInputStream(".\\src\\test\\resources\\TD.xlsx");
		Workbook wb = WorkbookFactory.create(efis);
		String LN = wb.getSheet("Contacts").getRow(1).getCell(2).toString();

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
		Actions action = new Actions(driver);
		action.moveToElement(logout).perform();
		driver.findElement(By.linkText("Sign Out")).click();

		// Step-8 close browser
		driver.quit();

	}

}
