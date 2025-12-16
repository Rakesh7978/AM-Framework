package practice;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Tc4 {

	public static void main(String[] args) {

		// Step-1 Lunch Browser
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		// Step-2 Login to application with valid credential
		driver.get("http://localhost:8888/");
		driver.findElement(By.name("user_name")).sendKeys("admin");
		driver.findElement(By.name("user_password")).sendKeys("password");
		driver.findElement(By.id("submitButton")).click();

		// Step-3 navigate to organization link
		driver.findElement(By.linkText("Organizations")).click();

		// Generate Random number
		Random r = new Random();
		int randomvalue = r.nextInt(1000);

		// Step-4 click on create organization lookup image
		driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();

		// Step-5 create organization with mandatory field
		driver.findElement(By.name("accountname")).sendKeys("Tmmmm" + randomvalue);

		// Step-6 Select Energy in industry dropdown
		WebElement industry = driver.findElement(By.name("industry"));
		Select indsel = new Select(industry);
		indsel.selectByVisibleText("Energy");
		
		//Step-7 select customer in type dropdown
		WebElement type = driver.findElement(By.xpath("//select[@name='accounttype']"));
		Select typedd = new Select(type);
		typedd.selectByVisibleText("Customer");

		// Step-7 Save and Verify
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		String orgname = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if (orgname.contains("Tmmmm" + randomvalue)) {
			System.out.println(orgname + "-------Passed");
		} else {
			System.out.println(orgname + "--------Failed");
		}

		// Step-8 Logout of Application
		WebElement logout = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
		Actions action = new Actions(driver);
		action.moveToElement(logout).perform();
		driver.findElement(By.linkText("Sign Out")).click();

		// Step-9 close browser
		driver.quit();

	}

}
