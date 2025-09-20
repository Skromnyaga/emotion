package specs.account;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.Test;
import specs.BaseTest;

public class NotificationTest extends BaseTest {

    @Description("Change switch buttons settings and drop downs, and set it back to default configs")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void changeSwitchButtonsAndDropDown() {
        sidebarBlock.openingAccount();
        sidebarBlock.openingNotificationsSettings();
        notificationsPage.checkSwitchButtons();
        notificationsPage.setDefaultSwitchButtons();
        notificationsPage.checkDropDownContent();
    }
}
