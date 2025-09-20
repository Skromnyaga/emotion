package specs.administrationSettings.systemText;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.Test;
import specs.BaseTest;

import static specs.BaseConstant.SystemText.DEFAULT_BASIC_TEXT;
import static specs.BaseConstant.SystemText.TEST_BASIC_TEXT;

public class SystemTextTest extends BaseTest {

    @Description("")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void systemTextEdit() {
        sidebarBlock.openAdminTools();
        sidebarBlock.openingAdminSettings();
        sidebarBlock.openingSystemText();
        systemTextPage.checkSystemTextIsDisplayed();
        systemTextPage.changeBasicAccountText(TEST_BASIC_TEXT);
        systemTextPage.checkBasicAccountTextIsChanged();
        systemTextPage.setDefaultBasicAccountText(DEFAULT_BASIC_TEXT);
        systemTextPage.createSystemTextWithEmptyFields();
    }
}