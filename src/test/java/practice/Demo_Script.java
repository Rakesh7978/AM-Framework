package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Demo_Script {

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

		// Step-3 navigate to contacts
		driver.findElement(By.linkText("Contacts")).click();

		// Step-4 click on create contact lookup image
		driver.findElement(By.xpath("//img[@alt='Create Contact...']")).click();

		// Step-5 create contact with mandatory field
		driver.findElement(By.name("lastname")).sendKeys("Mohapatra");

		// Step-6 Save and verify
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		String lastname = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if (lastname.contains("Mohapatra")) {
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
