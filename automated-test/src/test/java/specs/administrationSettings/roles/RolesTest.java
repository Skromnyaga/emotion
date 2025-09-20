package specs.administrationSettings.roles;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.Test;
import specs.BaseTest;

import static specs.BaseConstant.Roles.SYSTEM_ADMIN_ROLE;

public class RolesTest extends BaseTest {

    @Description("")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void selectAllCheckboxesRoles() {
        sidebarBlock.openAdminTools();
        sidebarBlock.openingAdminSettings();
        sidebarBlock.openingRoles();
        rolesPage.checkRolesIsDisplayed();
        rolesPage.checkRolesIsClickable(SYSTEM_ADMIN_ROLE);
    }
}