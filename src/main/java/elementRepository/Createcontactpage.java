package elementRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Createcontactpage {
	
	//constructer
	public Createcontactpage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(name = "lastname")
	private WebElement lastnametextfield;
	
	@FindAll({@FindBy(xpath="//input[@title='Save [Alt+S]']"), @FindBy(xpath = "//input[@class='crmbutton small save']")})
	private WebElement savebutton;
	
	@FindBy(xpath = "//img[contains(@onclick,'return window.open')]")
	private WebElement orglookupimage;

	public WebElement getOrglookupimage() {
		return orglookupimage;
	}

	public void setOrglookupimage(WebElement orglookupimage) {
		this.orglookupimage = orglookupimage;
	}

	public WebElement getLastnametextfield() {
		return lastnametextfield;
	}

	public WebElement getSavebutton() {
		return savebutton;
	}
	
	

}
