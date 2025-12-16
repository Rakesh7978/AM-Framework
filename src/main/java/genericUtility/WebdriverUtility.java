package genericUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * @author Rakesh
 * Maximize the browser, Minimize the browser
 * Implicit Wait, Explicit Wait
 * Dropdown Handling(Select class)
 * iframe
 * Mouse and keyboard action(Actions class)
 * Popup Handleing
 * Webpage screenshot
 * Switch to window
 */

public class WebdriverUtility {
	
	/**
	 * This method is used to maximize the browser provided driver
	 * @param driver
	 */
	public void toMaximize(WebDriver driver) {
		driver.manage().window().maximize();
	}
	
	
	/**
	 * This method is used to minimize the browser provided driver
	 * @param driver
	 */
	public void toMinimize(WebDriver driver) {
		driver.manage().window().minimize();
	}
	
	
	/**
	 * This method is used to wait until the element loaded in Webpage(Implicit wait)
	 * @param driver
	 */
	public void waitforElement(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	}
	
	
	/*This methos will wait until the element is clickable provided driver and element*
	 * 
	 * @param driver
	 * @param element
	 */
	public void elementToBeClickable(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	
	
	/**
	 * This metnod will wait until the visibility of element provided driver and element
	 * @param driver
	 * @param element
	 */
	public void visibilityOfElement(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	
	/**
	 * This method is used to Handle Dropdown using Index
	 * @param element
	 * @param index
	 */
	public void toHandleDropdown(WebElement element,int index) {
		Select select = new Select(element);
		select.selectByIndex(index);
	}
	
	
	/**
	 * This method is used to handle Dropdown using value provided with dropdown element and value
	 * @param element
	 * @param value
	 */
	public void toHandleDropdown(WebElement element, String value) {
		Select select = new Select(element);
		select.selectByValue(value);
	}
	
	
	/**
	 * This Method is used to handle dropdown using value provided dropdownelement and value
	 * @param value
	 * @param element
	 */
	public void toHandleDropdown(String value, WebElement element) {
		Select select = new Select(element);
		select.selectByVisibleText(value);
	}
	
	
	/**
	 * This method will switch driver control to frame using Index
	 * @param driver
	 * @param index
	 */
	public void toHandleFrame(WebDriver driver, int index) {
		driver.switchTo().frame(index);
	}
	

	/**
	 * This method will switch driver control to frame using id or name
	 * @param driver
	 * @param name_id
	 */
	public void toHandleFrame(WebDriver driver, String name_id) {
		driver.switchTo().frame(name_id);
	}
	
	
	/**
	 * This method will switch driver control to frame using webelement
	 * @param driver
	 * @param element
	 */
	public void toHandleFrame(WebDriver driver, WebElement element) {
		driver.switchTo().frame(element);
	}
	
	
	/**
	 * This methos is used to swich the driver control to main page
	 * @param driver
	 */
	public void toHandleframe(WebDriver driver) {
		driver.switchTo().defaultContent();
	}
	
	
	/**
	 * This methos is used to perform Mouse Hover action Provided webdriver and element
	 * @param driver
	 * @param element
	 */
	public void toMouseHover(WebDriver driver, WebElement element) {
		Actions action = new Actions(driver);
		action.moveToElement(element).perform();
	}
	
	
	/**
	 * This methos is used to perform Right click action Provided webdriver and element
	 * @param driver
	 * @param element
	 */
	public void toRightClick(WebDriver driver, WebElement element) {
		Actions action = new Actions(driver);
		action.contextClick(element).perform();
	}
	
	
	/**
	 * This methos is used to perform Doubleclick action Provided webdriver and element
	 * @param driver
	 * @param element
	 */
	public void toDoubleClick(WebDriver driver, WebElement element) {
		Actions action = new Actions(driver);
		action.doubleClick(element).perform();
	}
	
	
	/**
	 * This methos is used to perform Drag and Drop action Provided webdriver and element
	 * @param driver
	 * @param src
	 * @param target
	 */
	public void toDragAndDrop(WebDriver driver, WebElement src, WebElement target) {
		Actions action = new Actions(driver);
		action.dragAndDrop(src, target).perform();
	}
	
	
	/**
	 * This Methos is used to handle Alertpopup By Accepting it provided driver
	 * @param driver
	 */
	public void toHandleAlertPopupByAccept(WebDriver driver) {
		Alert alertpopup = driver.switchTo().alert();
		alertpopup.accept();
	}
	
	
	/**
	 * This Methos is used to handle Alertpopup By Dismissing it provided driver
	 * @param driver
	 */
	public void tohandleAlertPopupByDismiss(WebDriver driver) {
		Alert alertpopup = driver.switchTo().alert();
		alertpopup.dismiss();
	}
	
	
	/**
	 * This Methos is used to capture Meassage in Alertpopup then accept it provided driver
	 * @param driver
	 * @return
	 */
	public String toCaptureAlertMessageAndAccept(WebDriver driver) {
		Alert alertpopup = driver.switchTo().alert();
		String alertMeaasge = alertpopup.getText();
		alertpopup.accept();
		return  alertMeaasge;
	}
	
	
	/**
	 * This methos is used to take screenshot of an entire webpage provided
	 * screenshotname and driver
	 * @param driver
	 * @param screenshotname
	 * @return 
	 * @throws IOException
	 */
	public String toTakeScreenshot(WebDriver driver, String screenshotname) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File src = new File("./errorShots/"+screenshotname+".png");
		FileHandler.copy(temp, src);
		return src.getAbsolutePath();//ExtentReports
	}
	
	
	/**
	 * This method is used to transfer driver control to window provided
	 * driver and particulat window title
	 * @param driver
	 * @param partialTitle
	 */
	public void toSwitchWindow(WebDriver driver, String partialTitle) {
		
		//To Capture all ids
		Set<String> allids = driver.getWindowHandles();
		
		//Traverse to every window and capture title
		for (String id : allids) {
			String title = driver.switchTo().window(id).getTitle();
			//compare the title captured with particular given
			if(title.contains(partialTitle)) {
				break;
				
			}
		}
		
	}
}
