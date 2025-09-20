package specs.administrationSettings.notificationsTemplates;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.Test;
import specs.BaseTest;

public class NotificationsTemplatesTest extends BaseTest {

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1194")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkBillingTemplateCreditLimit() {
        sidebarBlock.openAdminTools();
        sidebarBlock.openingAdminSettings();
        sidebarBlock.openingNotificationTemplates();
        notificationsTemplatesPage.openBillingTemplates();
        notificationsTemplatesPage.checkCreditLimitTemplate();
        notificationsTemplatesPage.checkSupportedFields();
    }
    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1194")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkBillingTemplateSuspendLimit() {
        sidebarBlock.openAdminTools();
        sidebarBlock.openingAdminSettings();
        sidebarBlock.openingNotificationTemplates();
        notificationsTemplatesPage.openBillingTemplates();
        notificationsTemplatesPage.checkSuspendLimitTemplate();
        notificationsTemplatesPage.checkSupportedFields();
    }
    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1194")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkBillingTemplatePaymentRequestIssued() {
        sidebarBlock.openAdminTools();
        sidebarBlock.openingAdminSettings();
        sidebarBlock.openingNotificationTemplates();
        notificationsTemplatesPage.openBillingTemplates();
        notificationsTemplatesPage.checkPaymentRequestIssuedTemplate();
        notificationsTemplatesPage.checkSupportedFields();
    }
    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1194")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkBillingTemplateBalancePaidSuccessfully() {
        sidebarBlock.openAdminTools();
        sidebarBlock.openingAdminSettings();
        sidebarBlock.openingNotificationTemplates();
        notificationsTemplatesPage.openBillingTemplates();
        notificationsTemplatesPage.checkBalancePayedSuccessfullyTemplate();
        notificationsTemplatesPage.checkSupportedFields();
    }
    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1194")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkBillingTemplatePaymentRejected() {
        sidebarBlock.openAdminTools();
        sidebarBlock.openingAdminSettings();
        sidebarBlock.openingNotificationTemplates();
        notificationsTemplatesPage.openBillingTemplates();
        notificationsTemplatesPage.checkPaymentRejectedTemplate();
        notificationsTemplatesPage.checkSupportedFields();
    }
    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1194")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkBillingTemplateBalanceAddedDev() {
        sidebarBlock.openAdminTools();
        sidebarBlock.openingAdminSettings();
        sidebarBlock.openingNotificationTemplates();
        notificationsTemplatesPage.openBillingTemplates();
        notificationsTemplatesPage.checkBalanceAddedDevTemplate();
        notificationsTemplatesPage.checkSupportedFields();
    }
    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1194")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkBillingTemplateBalanceAddedManual() {
        sidebarBlock.openAdminTools();
        sidebarBlock.openingAdminSettings();
        sidebarBlock.openingNotificationTemplates();
        notificationsTemplatesPage.openBillingTemplates();
        notificationsTemplatesPage.checkBalanceAddedManualTemplate();
        notificationsTemplatesPage.checkSupportedFields();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1194")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkAccountUpgradedTemplate() {
        sidebarBlock.openAdminTools();
        sidebarBlock.openingAdminSettings();
        sidebarBlock.openingNotificationTemplates();
        notificationsTemplatesPage.openAccountTemplates();
        notificationsTemplatesPage.checkAccountUpgradedTemplate();
        notificationsTemplatesPage.checkSupportedFields();
    }
    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1194")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkAccountDowngradedTemplate() {
        sidebarBlock.openAdminTools();
        sidebarBlock.openingAdminSettings();
        sidebarBlock.openingNotificationTemplates();
        notificationsTemplatesPage.openAccountTemplates();
        notificationsTemplatesPage.checkAccountDowngradedTemplate();
        notificationsTemplatesPage.checkSupportedFields();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1321")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkWelcomeToHubTemplateSupportedFields() {
        sidebarBlock.openAdminTools();
        sidebarBlock.openingAdminSettings();
        sidebarBlock.openingNotificationTemplates();
        notificationsTemplatesPage.openUserList();
        notificationsTemplatesPage.openWelcomeToHubTemplate();
        notificationsTemplatesPage.checkingSupportedFieldsFirstAndLastName();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1324")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkSignatureTemplate() {
        sidebarBlock.openAdminTools();
        sidebarBlock.openingAdminSettings();
        sidebarBlock.openingNotificationTemplates();
        notificationsTemplatesPage.openTemplatesList();
        notificationsTemplatesPage.openSignatureTemplate();
    }
}
