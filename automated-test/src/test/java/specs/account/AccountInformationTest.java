package specs.account;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.Test;
import specs.BaseTest;

import static specs.BaseConstant.ChangeOrganizationInfo.*;
import static specs.BaseConstant.ChangePersonalInfo.WEBPAGE;

public class AccountInformationTest extends BaseTest {

    @Description("Open the organization module, fill all of inputs with valid values and update organization info")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkOrganizationInformation() {
        organizationInformationPage.openOrganizationInfo();
        organizationInformationPage.changeCompanyDetails(
                COMPANY_NAME,
                WEBPAGE,
                VAT_TAX_ID,
                NOTIFICATIONS_EMAIL,
                INVOICES_EMAIL,
                PROVINCE,
                CITY,
                STREET_ADDRESS,
                ZIP_CODE,
                BILLING_EMAIL);
        organizationInformationPage.checkSetChangesSuccessfully();
        organizationInformationPage.uploadNewOrganizationImage();
        organizationInformationPage.uploadOldOrganizationImage();
    }

    @Description("Open organization page and clear inputs to check error text")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkAccountInputsErrorText() {
        organizationInformationPage.openOrganizationInfo();
        organizationInformationPage.changeOrgNameWithEmptyField();
        organizationInformationPage.checkErrorText();
        organizationInformationPage.changeCompanyWebsiteWithEmptyField();
        organizationInformationPage.checkErrorText();
        organizationInformationPage.changeVatTaxIdWithEmptyField();
        organizationInformationPage.checkErrorText();
        organizationInformationPage.changeNotificationsEmailWithEmptyField();
        organizationInformationPage.checkErrorText();
        organizationInformationPage.changeInvoicesEmailWithEmptyField();
        organizationInformationPage.checkErrorText();
        organizationInformationPage.changeZipCodeWithEmptyField();
        organizationInformationPage.checkErrorText();
        organizationInformationPage.changeCityWithEmptyField();
        organizationInformationPage.checkErrorText();
        organizationInformationPage.changeProvinceWithEmptyField();
        organizationInformationPage.checkErrorText();
        organizationInformationPage.changeStreetAddressWithEmptyField();
        organizationInformationPage.checkErrorText();
    }

    @Description("Fill the notifications and invoices emails with invalid value and looking for error text")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void fillNotificationAndInvoicesEmailsWithInvalidValue() {
        organizationInformationPage.openOrganizationInfo();
        organizationInformationPage.fillInvalidEmailIntoNotificationsAndInvoicesInputs(INVALID_NOTIFICATIONS_EMAIL, INVALID_INVOICES_EMAIL);
        organizationInformationPage.checkInvalidEmailsInNotificationsAndInvoicesInputs();
    }
}