package specs.billing;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import pages.login.LoginPage;
import specs.BaseTest;

import static specs.BaseConstant.LoginInformation.*;
import static specs.BaseConstant.PaymentInformation.*;
import static specs.BaseConstant.ProjectInformation.APPROVE_ACTION;

public class PaymentTest extends BaseTest {

    LoginPage loginPage = new LoginPage();

    @Description("Open billing and trying to add payment method with empty fields")
    @Severity(SeverityLevel.BLOCKER)
    @Disabled
    @Test
    public void addingNewPaymentMethodWithEmptyFields() {
        sidebarBlock.openingAccount();
        sidebarBlock.openingBilling();
        sidebarBlock.openingPayment();
        paymentPage.clearCardFields();
        paymentPage.checkFieldsAreRequired();
    }

    @Description("Open billing and trying to add payment method with invalid card number")
    @Severity(SeverityLevel.BLOCKER)
    @Disabled
    @Test
    public void addPaymentMethodWithInvalidCardNumber() {
        sidebarBlock.openingAccount();
        sidebarBlock.openingBilling();
        sidebarBlock.openingPayment();
        paymentPage.checkingCardTextRow();
        paymentPage.checkingRecommendedBlocks();
        paymentPage.addPaymentMethodWithInvalidCardNumber(INVALID_CARD_NUMBER);
        paymentPage.checkCardNumberError();
    }

    @Description("Open billing and trying to add payment method with invalid card number")
    @Severity(SeverityLevel.BLOCKER)
    @Disabled
    @Test
    public void addPaymentMethodWithInvalidCardCvv() {
        sidebarBlock.openingAccount();
        sidebarBlock.openingBilling();
        sidebarBlock.openingPayment();
        paymentPage.checkingCardTextRow();
        paymentPage.checkingRecommendedBlocks();
        paymentPage.addPaymentMethodWithInvalidCardCvv(INVALID_CARD_CVV);
        paymentPage.checkCardCvvError();
    }

    @Description("Open billing and trying to add payment method with invalid card owner ID")
    @Severity(SeverityLevel.BLOCKER)
    @Disabled
    @Test
    public void addPaymentMethodWithInvalidCardOwnerId() {
        sidebarBlock.openingAccount();
        sidebarBlock.openingBilling();
        sidebarBlock.openingPayment();
        paymentPage.checkingCardTextRow();
        paymentPage.checkingRecommendedBlocks();
        paymentPage.addPaymentMethodWithInvalidOwnerId(INVALID_CARD_OWNER_ID);
        paymentPage.checkCardCvvError();
    }


    @Description
    @Severity(SeverityLevel.BLOCKER)
    @Disabled
    @Test
    public void  addValidPaymentMethod() {
        sidebarBlock.openingAccount();
        sidebarBlock.openingBilling();
        sidebarBlock.openingPayment();
        paymentPage.addCreditCard();
        paymentPage.checkCardIsCreated();
        paymentPage.addCreditCard();
        paymentPage.checkBackUpCardIsCreated();
        paymentPage.setCardAsPrimary();
        paymentPage.enableAutoRechargeSwitchButton();
        paymentPage.openAutoRechargeSettings();
        paymentPage.saveAutoRechargeFieldsAsEmpty();
        paymentPage.checkAutoRechargeErrorText();
        paymentPage.fillAutoRechargeFieldsWithInvalidValue(
                INVALID_BALANCE_IS_BELOW,
                INVALID_TOPUP_MY_CREDITS);
        paymentPage.checkAutoRechargeErrorText();
        paymentPage.fillAutoRechargeFieldsWithValidValue(
                BALANCE_IS_BELOW,
                TOPUP_MY_CREDITS);
        paymentPage.checkDataIsSavedSuccess();
        paymentPage.fillAutoRechargeNotificationsEmailField(DEFAULT_USER_LOGIN);
        paymentPage.checkNotificationsEmailErrorTextAfterClearField();
        paymentPage.deleteCreatedCards(APPROVE_ACTION);
        paymentPage.checkUpgradeAccountIcon();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1117")
    @Severity(SeverityLevel.BLOCKER)
    @Disabled
    @Test
    public void checkIconPopupWindowWithCreditCard() {
        sidebarBlock.openingAccount();
        sidebarBlock.openingBilling();
        sidebarBlock.openingPayment();
        paymentPage.addCreditCard();
        loginPage.logout();
        loginPage.login(LOGIN, PASSWORD);
        paymentPage.checkBuyCreditsIconPopupWithPaymentMethod();
        sidebarBlock.openingAccount();
        sidebarBlock.openingBilling();
        sidebarBlock.openingPayment();
        paymentPage.deleteCreatedCards(APPROVE_ACTION);
        paymentPage.checkUpgradeAccountIcon();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1126")
    @Severity(SeverityLevel.NORMAL)
    @Disabled
    @Test
    public void checkCardsLogo() {
        sidebarBlock.openingAccount();
        sidebarBlock.openingBilling();
        sidebarBlock.openingPayment();
        paymentPage.addPrimaryPaymentMethodWithValidValue(
                PAYMENT_FIRST_NAME,
                PAYMENT_LAST_NAME,
                CARD_NUMBER,
                CARD_DATE,
                CARD_CVV);
        paymentPage.addPrimaryPaymentMethodWithValidValue(
                PAYMENT_FIRST_NAME,
                PAYMENT_LAST_NAME,
                AMERICAN_EXPRESS_NUMBER,
                AMERICAN_EXPRESS_DATE,
                AMERICAN_EXPRESS_CVV);
        paymentPage.addBackupPaymentMethodWithValidValue(
                PAYMENT_FIRST_NAME,
                PAYMENT_LAST_NAME,
                UNION_PAY_NUMBER,
                UNION_PAY_DATE,
                UNION_PAY_CVV);
        paymentPage.addBackupPaymentMethodWithValidValue(
                PAYMENT_FIRST_NAME,
                PAYMENT_LAST_NAME,
                DISCOVER_NUMBER,
                DISCOVER_DATE,
                DISCOVER_CVV);
        paymentPage.addBackupPaymentMethodWithValidValue(
                PAYMENT_FIRST_NAME,
                PAYMENT_LAST_NAME,
                JCB_NUMBER,
                JCB_DATE,
                JCB_CVV);
        paymentPage.checkCardsSvgLogos();
        paymentPage.deleteCreatedCards(APPROVE_ACTION);
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1148")
    @Severity(SeverityLevel.NORMAL)
    @Disabled
    @Test
    public void checkSwitchButtonsIsDisabledAndNotificationWindow() {
        sidebarBlock.openingAccount();
        sidebarBlock.openingBilling();
        sidebarBlock.openingPayment();
        paymentPage.openAutoRechargeSettings();
        paymentPage.checkAutoRechargeSwitchButtonIsDisabled();
        paymentPage.checkLowBalanceNotificationSwitchButtonIsDisabled();
    }

    @Description("Adding payment method with invalid exp. date")
    @Severity(SeverityLevel.NORMAL)
    @Disabled
    @Test
    public void addCardWithInvalidExpDate() {
        sidebarBlock.openingAccount();
        sidebarBlock.openingBilling();
        sidebarBlock.openingPayment();
        paymentPage.addPaymentMethodWithInvalidValue(
                PAYMENT_FIRST_NAME,
                PAYMENT_LAST_NAME,
                WRONG_EXP_DATE_CARD_NUMBER,
                WRONG_EXP_DATE_CARD_DATE,
                CARD_CVV);
        paymentPage.checkErrorPopup();
    }

    @Description("")
    @Severity(SeverityLevel.NORMAL)
    @Disabled
    @Test
    public void movingToOverviewByBreadcrumbs() {
        sidebarBlock.openingAccount();
        sidebarBlock.openingBilling();
        sidebarBlock.openingPayment();
        paymentPage.movingToOverviewByBreadcrumbs();
    }

}
