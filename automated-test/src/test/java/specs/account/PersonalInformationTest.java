package specs.account;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.Test;
import specs.BaseTest;

import static specs.BaseConstant.ChangePersonalInfo.*;
import static specs.BaseConstant.RegistrationInformation.FIRST_NAME;
import static specs.BaseConstant.RegistrationInformation.LAST_NAME;

public class PersonalInformationTest extends BaseTest {

    @Description("Open the Settings - personal information module and change all information and password")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void changePersonalData() {
        personalInformationPage.openSettingsModule();
        personalInformationPage.changePersonalInfo(
                FIRST_NAME,
                LAST_NAME,
                JOB_TITLE,
                OFFICE_NUMBER,
                EXT_NUMBER,
                WEBPAGE);
        personalInformationPage.changePassword(
                CURRENT_PASSWORD,
                NEW_PASSWORD,
                REPEAT_PASSWORD);
        personalInformationPage.checkChanges();
        personalInformationPage.uploadProfileImage();
    }

    @Description("Open the Settings - personal information module and change all information with empty fields")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void changePersonalDataWithEmptyFields() {
        personalInformationPage.openSettingsModule();
        personalInformationPage.changePersonalInfoWithEmptyFields();
        personalInformationPage.checkErrorTextWithEmptyFields();
    }
}