package organizationsTest;
import java.io.IOException;
import java.util.Random;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import elementRepository.CreateOrganizations;
import elementRepository.Homepage;
import elementRepository.Organizationinfo;
import elementRepository.Organizationspage;
import genericUtility.BaseClass;
import genericUtility.Excelfile_Utility;
import genericUtility.WebdriverUtility;
@Listeners(genericUtility.ListnersImplementation.class)

public class ToCreateorganizationWithDDTest extends BaseClass{

	@Test(groups = "Regression")
	public void toCerateOrganization_002() throws EncryptedDocumentException, IOException {
		Homepage hp = new Homepage(driver);
		hp.getOrganizationlink().click();
		Organizationspage onp = new Organizationspage(driver);
		onp.getCreaateOrganizationlink().click();
		Excelfile_Utility eutil = new Excelfile_Utility();
		String ORGNM = eutil.toReadDataFromExcelfile("Organization", 1, 2);
		Random r = new Random();
		int ranval = r.nextInt(1000);
		CreateOrganizations con = new CreateOrganizations(driver);
		con.getOrganizationnametextfield().sendKeys(ORGNM+ranval);
		WebElement ind = con.getIndustrydropdown();
		WebdriverUtility wutil = new WebdriverUtility();
		wutil.toHandleDropdown(ind, "Chemicals");
		con.getSavebutton().click();
		Organizationinfo oi = new Organizationinfo(driver);
		String orgnm = oi.getOrganzationinfo().getText();
		Assert.assertTrue(orgnm.contains(ORGNM));
	}
}
