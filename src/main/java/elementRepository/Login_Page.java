package elementRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_Page {
	
	//constructer
	public Login_Page(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="user_name")
	private WebElement usernameTextField;
	
	@FindAll({@FindBy(name="user_password"), @FindBy(xpath = "//input[@type='password']")})
	private WebElement passwordtextfield;
	
	@FindBy(id="submitButton")
	private WebElement loginbutton;

	public WebElement getUsernameTextField() {
		return usernameTextField;
	}

	public WebElement getPasswordtextfield() {
		return passwordtextfield;
	}

	public WebElement getLoginbutton() {
		return loginbutton;
	}
	
	

}
