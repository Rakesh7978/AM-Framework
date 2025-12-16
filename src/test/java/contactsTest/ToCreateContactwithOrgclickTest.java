package contactsTest;
import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import elementRepository.Continfopage;
import elementRepository.Createcontactpage;
import elementRepository.Homepage;
import elementRepository.contactspage;
import genericUtility.BaseClass;
import genericUtility.Excelfile_Utility;
import genericUtility.WebdriverUtility;

@Listeners(genericUtility.ListnersImplementation.class)

public class ToCreateContactwithOrgclickTest extends BaseClass {

	@Test(groups = "smoke")
	public void toCreateContactAndClickOrg_005() throws EncryptedDocumentException, IOException {
		Homepage hp = new Homepage(driver);
		hp.getContactlink().click();
		contactspage cp = new contactspage(driver);
		cp.getCreatecontactlink().click();
		Excelfile_Utility eutil = new Excelfile_Utility();
		String CONT = eutil.toReadDataFromExcelfile("Contacts", 1, 2);
		Createcontactpage ccp = new Createcontactpage(driver);
		ccp.getLastnametextfield().sendKeys(CONT);
		ccp.getOrglookupimage().click();
		WebdriverUtility wutil = new WebdriverUtility();
		wutil.toSwitchWindow(driver, "Accounts");
		driver.findElement(By.linkText("aaa")).click();
		wutil.toSwitchWindow(driver, "Contacts");
		ccp.getSavebutton().click();
		Continfopage cip = new Continfopage(driver);
		String lastname = cip.getHeaderelement().getText();
		Assert.assertTrue(lastname.contains(CONT));

	}
}
