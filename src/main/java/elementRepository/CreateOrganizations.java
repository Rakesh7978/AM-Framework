package elementRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateOrganizations {
	
	public CreateOrganizations(WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(name="accountname")
	private WebElement organizationnametextfield;
	
	
	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement savebutton;
	
	@FindBy(name="industry")
	private WebElement industrydropdown;
	
	@FindBy(name="accounttype")
	private WebElement accounttypedropdown;

	public WebElement getOrganizationnametextfield() {
		return organizationnametextfield;
	}

	public WebElement getSavebutton() {
		return savebutton;
	}

	public WebElement getIndustrydropdown() {
		return industrydropdown;
	}

	public WebElement getAccounttypedropdown() {
		return accounttypedropdown;
	}
	
	
	
	

}
