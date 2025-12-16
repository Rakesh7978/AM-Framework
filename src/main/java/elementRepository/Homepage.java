package elementRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
	
	//constructer
	public Homepage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText="Contacts")
	private WebElement contactlink;
	
	@FindBy(linkText = "Organizations")
	private WebElement organizationlink;
	
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement logout;
	
	@FindBy(linkText = "Sign Out")
	private WebElement signout;

	public WebElement getContactlink() {
		return contactlink;
	}

	public WebElement getOrganizationlink() {
		return organizationlink;
	}

	public WebElement getLogout() {
		return logout;
	}

	public WebElement getSignout() {
		return signout;
	}
	
	

}
