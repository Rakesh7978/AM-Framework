package organizationsTest;
import java.io.IOException;
import java.util.Random;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import elementRepository.Continfopage;
import elementRepository.CreateOrganizations;
import elementRepository.Homepage;
import elementRepository.Organizationspage;
import genericUtility.BaseClass;
import genericUtility.Excelfile_Utility;
import genericUtility.WebdriverUtility;
@Listeners(genericUtility.ListnersImplementation.class)

public class ToSelectIndustryAndTitleTest extends BaseClass{
	
	@Test(groups = "Regression")
	public void toSelectIndustryAndTitle_003() throws EncryptedDocumentException, IOException {
		//Navigate to OrganizationLink
		Homepage hp = new Homepage(driver);
		hp.getOrganizationlink().click();
		
		//Click on Organization lookup image
		Organizationspage op = new Organizationspage(driver);
		op.getCreaateOrganizationlink().click();
		
		Random r = new Random();
		int randva = r.nextInt(10000);
		
		//Create organization with Mandatory field
		Excelfile_Utility eutil = new Excelfile_Utility();
		String ORGNM = eutil.toReadDataFromExcelfile("Organization", 1, 2);
		CreateOrganizations co = new CreateOrganizations(driver);
		co.getOrganizationnametextfield().sendKeys(ORGNM+randva);
		WebElement IND = co.getIndustrydropdown();
		WebElement Type = co.getAccounttypedropdown();
		WebdriverUtility wutil = new WebdriverUtility();
		
		//Slelect Energy in Industry dd
		wutil.toHandleDropdown(IND, "Energy");
		//Select Cust in type dd
		wutil.toHandleDropdown(Type, "Customer");
		
		//Save and Verify
		co.getSavebutton().click();
		Continfopage ci = new Continfopage(driver);
		String orgname = ci.getHeaderelement().getText();
		Assert.assertTrue(orgname.contains(ORGNM));
		
		
		
	}

}
