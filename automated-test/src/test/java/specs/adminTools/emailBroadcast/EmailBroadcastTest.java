package specs.adminTools.emailBroadcast;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.Test;
import specs.BaseTest;

import static specs.BaseConstant.ChangeOrganizationInfo.COMPANY_NAME;
import static specs.BaseConstant.PaymentsReport.ORG_NAME;

public class EmailBroadcastTest extends BaseTest {

    @Description("ND-1085; ND-1414")
    @Severity(SeverityLevel.MINOR)
    @Test
    public void emailBroadcastFiltersAndModalWindow() {
        sidebarBlock.openAdminTools();
        sidebarBlock.openingEmailBroadcast();
        emailBroadcastPage.checkingFiltersAndPaginator(ORG_NAME);
        emailBroadcastPage.openingBroadcastModal(COMPANY_NAME);
        emailBroadcastPage.checkingBroadcastModal();
    }

    @Description("ND-1563")
    @Severity(SeverityLevel.MINOR)
    @Test
    public void checkingTemplateList() {
        sidebarBlock.openAdminTools();
        sidebarBlock.openingEmailBroadcast();
        emailBroadcastPage.openingBroadcastModal(COMPANY_NAME);
        emailBroadcastPage.checkSignatureTemplateDropdown();
    }
}
