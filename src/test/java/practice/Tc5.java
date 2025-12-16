package practice;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Tc5 {

	public static void main(String[] args) throws InterruptedException {

		/// Step-1 :-Launch Browser
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		// Step :-2 Login to application with valid credentials
		driver.get("http://localhost:8888/");
		driver.findElement(By.name("user_name")).sendKeys("admin");
		driver.findElement(By.name("user_password")).sendKeys("password");
		driver.findElement(By.id("submitButton")).click();

		// Step 3:- Navigate to contacts link
		driver.findElement(By.linkText("Contacts")).click();

		// Step 4:-Click on contact create contact look up image
		driver.findElement(By.xpath("//img[@alt='Create Contact...']")).click();

		// Step 5:-Create Contact with mandatory fields
		driver.findElement(By.name("lastname")).sendKeys("chim");

		// Step 6:- Select the organization from Organization look up image

		driver.findElement(By.xpath("//img[contains(@onclick,'return window.open')]")).click();

		String parentID = driver.getWindowHandle();
		Set<String> allids = driver.getWindowHandles();

		allids.remove(parentID);
		for (String id : allids) {
			driver.switchTo().window(id);
			Thread.sleep(3000);
		}
		driver.findElement(By.linkText("aaa")).click();
		driver.switchTo().window(parentID);

		// Step 7:-Save and Verify
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		String lastname = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if (lastname.contains("chim")) {
			System.out.println(lastname + "___passed");
		} else {
			System.out.println(lastname + "___failed");
		}

		// Step 8:- Logout of Application
		WebElement logoutEle = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
		Actions action = new Actions(driver);
		action.moveToElement(logoutEle).perform();
		driver.findElement(By.linkText("Sign Out")).click();

		// Step 8:- To close
		driver.quit();

	}

}
