package specs.billing;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import pages.billing.PaymentPage;
import pages.login.LoginPage;
import specs.BaseTest;

import static specs.BaseConstant.LoginInformation.LOGIN_USER_WITHOUT_BILLING;
import static specs.BaseConstant.LoginInformation.PASS_USER_WITHOUT_BILLING;
import static specs.BaseConstant.PaymentInformation.*;
import static specs.BaseConstant.ProjectInformation.APPROVE_ACTION;

public class OverviewTest extends BaseTest {

    PaymentPage paymentPage = new PaymentPage();
    LoginPage loginPage = new LoginPage();

    //18.06.2025
    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1107 ; https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1109 ; https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1069")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void testingBuyCreditsPopupWindows() {
        sidebarBlock.openingAccount();
        sidebarBlock.openingBilling();
        sidebarBlock.openingPayment();
        paymentPage.addCreditCard();
        sidebarBlock.openingBilling();
        sidebarBlock.openingOverview();
        overviewPage.checkingBillingOverviewDashboardFrame();
        overviewPage.checkPurchaseCreditsWithCard(PAYMENT_AMOUNT);
        sidebarBlock.openingPayment();
        paymentPage.deleteCreatedCards(APPROVE_ACTION);
        sidebarBlock.openingOverview();
        overviewPage.sendPaymentAmount(PAYMENT_AMOUNT);
        //overviewPage.makingPaymentByCard();
        overviewPage.checkPaymentSuccessModalWindow();
//        overviewPage.fillPaymentFields(
//                PAYMENT_FIRST_NAME,
//                PAYMENT_LAST_NAME,
//                CARD_NUMBER,
//                CARD_DATE,
//                CARD_CVV);
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1146")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void checkNegativeDownloadUsageReport() {
        loginPage.logout();
        loginPage.login(LOGIN_USER_WITHOUT_BILLING, PASS_USER_WITHOUT_BILLING);
        sidebarBlock.openingAccount();
        sidebarBlock.openingBilling();
        sidebarBlock.openingOverview();
        overviewPage.downloadUsageReportWithNoDateRange();
        overviewPage.checkErrorTextInDateRange();
        overviewPage.downloadUsageReportWithoutTransactions();
        overviewPage.checkNotificationWindow();
    }
}
