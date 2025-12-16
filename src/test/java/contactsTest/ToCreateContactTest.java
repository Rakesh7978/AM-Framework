package contactsTest;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import elementRepository.Continfopage;
import elementRepository.Createcontactpage;
import elementRepository.Homepage;
import elementRepository.contactspage;
import genericUtility.BaseClass;
import genericUtility.Excelfile_Utility;

@Listeners(genericUtility.ListnersImplementation.class)
public class ToCreateContactTest extends BaseClass{
	
	@Test(groups = "smoke")
	
	public void toCreateContact_001() throws EncryptedDocumentException, IOException {
		
		//navigate to contact links
		Homepage hp = new Homepage(driver);
		hp.getContactlink().click();
		//Click on create contact lookup image
		contactspage cp = new contactspage(driver);
		cp.getCreatecontactlink().click();
		
		//Create contact with Mandatory Fields
		Excelfile_Utility eutil = new Excelfile_Utility();
		String LN = eutil.toReadDataFromExcelfile("Contacts", 1, 2);
		Createcontactpage ccp = new Createcontactpage(driver);
		ccp.getLastnametextfield().sendKeys(LN);
		
		//Save and Verify
		ccp.getSavebutton().click();
		
		//Fail
		//Assert.fail();
		Continfopage cip = new Continfopage(driver);
		String Lastname = cip.getHeaderelement().getText();
		Assert.assertTrue(Lastname.contains(LN));
		
	}
	

}
