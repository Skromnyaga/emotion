package specs.account;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.Test;
import specs.BaseTest;
import utils.CustomFramework;

import static specs.BaseConstant.LoginInformation.LOGIN_WITHOUT_JSON_MODIFY_PERMISSION;

public class AccountUsersTest extends BaseTest {

    @Description("Check search by Email")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingSearchByEmail() {
        accountUsersPage.openOrganizationInfo();
        CustomFramework.searchByInput(LOGIN_WITHOUT_JSON_MODIFY_PERMISSION);
        accountUsersPage.checkEmail(LOGIN_WITHOUT_JSON_MODIFY_PERMISSION);
    }

    @Description("Successfully invite new user to organization")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void positiveInviteNewUserToOrganization() {
        sidebarBlock.openingAccount();
        sidebarBlock.openingAccountUsers();
        accountUsersPage.clickInviteNewUserButton();
        accountUsersPage.fillEmailFieldByNonExistingEmail();
        accountUsersPage.fillFirstNameField();
        accountUsersPage.fillSurnameField();
        accountUsersPage.chooseUserRole();
        accountUsersPage.chooseUserCountry();
        accountUsersPage.clickSaveButton();
        accountUsersPage.deleteLastUserInAccountUsersTable();
    }

    @Description("Successfully invite new user to organization")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void negativeInviteNewUserToOrganizationWhoAlreadyExists() {
        sidebarBlock.openingAccount();
        sidebarBlock.openingAccountUsers();
        accountUsersPage.clickInviteNewUserButton();
        accountUsersPage.fillEmailFieldByExistingEmail();
        accountUsersPage.fillFirstNameField();
        accountUsersPage.fillSurnameField();
        accountUsersPage.chooseUserRole();
        accountUsersPage.chooseUserCountry();
        accountUsersPage.clickSaveButton();
        accountUsersPage.checkUserAlreadyRegisterError();
    }
}
