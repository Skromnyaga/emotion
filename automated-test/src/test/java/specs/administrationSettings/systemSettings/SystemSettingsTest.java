package specs.administrationSettings.systemSettings;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import pages.login.LoginPage;
import specs.BaseTest;

import static specs.BaseConstant.LoginInformation.*;

public class SystemSettingsTest extends BaseTest {

    LoginPage loginPage = new LoginPage();

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1101")
    @Severity(SeverityLevel.NORMAL)
    @Disabled
    @Test
    public void checkSaveOfTheJson() {
        sidebarBlock.openAdminTools();
        sidebarBlock.openingAdminSettings();
        sidebarBlock.openingSystemSettings();
        systemSettingsPage.clickingSaveButton();
        systemSettingsPage.checkPositiveNotificationPopup();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1101")
    @Severity(SeverityLevel.NORMAL)
    @Disabled
    @Test
    public void checkThatSettingsIsDisappearForUserWithoutPermissions() {
        loginPage.logout();
        loginPage.login(LOGIN_WITHOUT_JSON_READ_PERMISSION, PASSWORD_WITHOUT_JSON_READ_PERMISSION);
        systemSettingsPage.checkSystemSettingsIsDisappear();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1101")
    @Severity(SeverityLevel.NORMAL)
    @Disabled
    @Test
    public void checkThatUserCannotEditJsonWithReadPermissions() {
        loginPage.logout();
        loginPage.login(LOGIN_WITHOUT_JSON_MODIFY_PERMISSION, DEFAULT_USER_PASS);
        sidebarBlock.openAdminTools();
        sidebarBlock.openingAdminSettings();
        sidebarBlock.openingSystemSettings();
        systemSettingsPage.checkThatSaveButtonIsNotVisible();
    }
}
