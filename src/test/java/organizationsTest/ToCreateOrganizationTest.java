package organizationsTest;

import java.io.IOException;
import java.util.Random;
import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import elementRepository.CreateOrganizations;
import elementRepository.Homepage;
import elementRepository.Organizationinfo;
import elementRepository.Organizationspage;
import genericUtility.BaseClass;
import genericUtility.Excelfile_Utility;

@Listeners(genericUtility.ListnersImplementation.class)

public class ToCreateOrganizationTest extends BaseClass {
	@Test(groups = "Regression")

	public void toCreateOrganization_001() throws EncryptedDocumentException, IOException {

		// Navigate to Organizationlink
		Homepage hp = new Homepage(driver);
		hp.getOrganizationlink().click();

		// Click on create organization lookup image
		Organizationspage orp = new Organizationspage(driver);
		orp.getCreaateOrganizationlink().click();

		Random r = new Random();
		int randomnum = r.nextInt(1000);

		// create organization with mandatoryfields
		Excelfile_Utility eutil = new Excelfile_Utility();
		String ORGNM = eutil.toReadDataFromExcelfile("Organization", 1, 2);
		CreateOrganizations co = new CreateOrganizations(driver);
		co.getOrganizationnametextfield().sendKeys(ORGNM + randomnum);

		// Save and Verify
		co.getSavebutton().click();

		// Fail
		//Assert.fail();
		Organizationinfo oi = new Organizationinfo(driver);
		String orgnm = oi.getOrganzationinfo().getText();
		Assert.assertTrue(orgnm.contains(ORGNM));

	}

}
