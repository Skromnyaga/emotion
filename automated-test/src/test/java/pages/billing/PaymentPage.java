package pages.billing;

import com.codeborne.selenide.*;
import org.openqa.selenium.Keys;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static utils.CustomFramework.clickAndClear;

public class PaymentPage {

    private final SelenideElement pageTitle = $x("//div[@class='breadcrumbs__title']");
    private final SelenideElement addPaymentMethodButton = $x("//div[@class='base-btn base-btn-add mt-4 add-payment-btn']");
    private final SelenideElement transactionSecurityText = $x("//div[@class='secured']");
    private final SelenideElement firstNameInput = $x("//input[@id='inputDocumentName']");
    private final SelenideElement lastNameInput = $x("//div[text()='Last Name ']/../..//input[@class='base-input-control']");
    private final SelenideElement cardNumberInput = $x("//input[@id='ccn']");
    private final SelenideElement expDateInput = $x("//input[@id='exp']");
    private final SelenideElement securityCodeInput = $x("//input[@id='cvv']");
    private final SelenideElement saveButton = $x("//span[@class='payment-btn-text']");
    private final SelenideElement primaryCardContentBlock = $x("//div[@class='card-content default']");
    private final SelenideElement backupCardContentBlock = $x("//div[@class='card-content']");
    private final SelenideElement primaryCardSettings = $x("//div[@class='hide-on-view settings-btn']");
    private final SelenideElement backupCardSettings = $x("(//div[@class='hide-on-view settings-btn'])[2]");
    private final SelenideElement setAsPrimaryText = $x("//span[normalize-space()='Set as primary']");
    private final SelenideElement primaryCloseCardSettingsIcon = $x("//*[name()='svg'][@class='close-setting']");
    private final SelenideElement backupCloseCardSettingsIcon = $x("(//*[name()='svg'][@class='close-setting'])[2]");
    private final SelenideElement removeButton = $x("//div[@class='base-btn base-btn-add delete-btn'][normalize-space()='Remove']");
    private final SelenideElement actionModalWindow = $x("//div[@class='modal-content form payments-remove-card-modal payments-remove-card-modal-2']");
    private final SelenideElement actionApproveInput = $x("//input[@class='base-input-control']");
    private final SelenideElement applyButton = $x("//div[@class='base-btn base-btn-red-color mr-2 btn-remove-2']");
    private final SelenideElement setCardAsPrimaryCheckbox = $x("//span[@class='base-checkbox-checkmark base-checkbox-checkmark-mr']");
    private final SelenideElement setPrimaryMethodText = $x("//div[normalize-space()='Set your primary payment method']");
    private final SelenideElement setBackupMethodText = $x("//div[normalize-space()='Set a backup payment method']");
    private final SelenideElement enableCreditsAutoRechargeText = $x("//div[normalize-space()='Auto-recharge']");
    private final SelenideElement autoRechargeSettings = $x("//div[contains(text(),'Auto-recharge Settings')]");
    private final SelenideElement autoRechargeSwitchButton = $x("//div[@class='toggle-container']");
    private final SelenideElement lowBalanceNotificationsSwitchButton = $x("(//div[@class='toggle-container'])[2]");
    private final SelenideElement savePreferencesButton = $x("//div[text()='Save']");
    private final SelenideElement paymentMethods = $x("//div[contains(text(),'Payment Methods')]");
    private final SelenideElement autoRechargeText = $x("//div[text()='Auto-recharge']");
    private final SelenideElement balanceIsBelowInput = $x("(//input[@type='number'])[1]");
    private final SelenideElement topUpMyCreditsInput = $x("(//input[@type='number'])[2]");
    private final SelenideElement notificationEmailInput = $x("(//input[@type='text'])[1]");
    private final SelenideElement notificationPopup = $x("//div[@class='badge-notify badge-notify-visible']");
    private final SelenideElement buyCreditsIcon = $x("//div[@class='base-btn base-btn-icon icon blue']");
    private final SelenideElement followingPaymentMethodText = $x("//div[normalize-space()='This purchase will be charged to the following payment method:']");
    private final SelenideElement purchaseCreditsPopupCloseIcon = $x("//div[@class='modal-close']");
    private final SelenideElement upgradeYourAccountIcon = $x("//div[@class='credits_badge header-payment']//div[@class='icon green']");
    private final SelenideElement masterCardCardLogo = $x("//div//*[@data-name='cc-mastercard.svg']");
    private final SelenideElement americanExpressCardLogo = $x("//div//*[@data-name='cc-americanexpress.svg']");
    private final SelenideElement unionPayCardLogo = $x("//div//*[@data-name='cc-unionpay.svg']");
    private final SelenideElement discoverCardLogo = $x("//div//*[@data-name='cc-discover.svg']");
    private final SelenideElement jcbCardLogo = $x("//div//*[@data-name='cc-jcb.svg']");
    private final SelenideElement lastCardDeleteText = $x("//div[@class='attention-modal-title text-center mb-3']");
    private final SelenideElement topUpMyCreditsText = $x("(//span[@class='snc'])[2]");
    private final SelenideElement errorPopup = $x("//div[@class='modal']");
    private final SelenideElement errorText = $x("//div[contains(text(),'Oh no!')]");
    private final SelenideElement tryAgainButton = $x("//div[contains(text(),'Try Again')]");
    private final SelenideElement noCardTextRow = $x("//div[@class='no-cards d-flex align-items-center gap-2']");
    private final SelenideElement primaryMethodRecommendedBlock = $x("//div[text()='Set your primary payment method']/../../..//div[@class='card-recommendation-content']");
    private final SelenideElement backupMethodRecommendedBlock = $x("//div[text()='Set a backup payment method']/../../..//div[@class='card-recommendation-content']");
    private final SelenideElement autoRechargeRecommendedBlock = $x("//div[text()='Enable credits auto-recharge']/../../..//div[@class='card-recommendation-content']");
    private final SelenideElement overviewBreadcrumbs = $x("//div[@class='breadcrumbs__item breadcrumbs__item-active'][text()='Overview']");
    private final SelenideElement disabledAutoRechargeSwitchButton = $x("//div[@class='base-toggle disabled']");
    private final SelenideElement disabledLowBalanceNotificationsSwitchButton = $x("(//div[@class='base-toggle disabled'])[2]");
    private final SelenideElement disabledAttentionText = $x("//div[@class='attention mt-4']");
    private final SelenideElement processButton = $x("//input[@value='Process']"); // add credit card button
    private final SelenideElement iframeID = $x("//*[@id='page_data']/div[1]/div[2]/div[1]/div/div[2]/div/div/div[3]/div[2]/iframe"); //switch to payment form
    private final SelenideElement paymentMethodWarningText = $x("//div[@class='modal-text-warning mb-1']");
    private final SelenideElement errorBlock = $("div.errorDiv");
    private final SelenideElement selectCardValidityYear = $x("//select[@id='selectCardValidityYear']");
    private final SelenideElement selectYearInValidyYear = $x("//*[@id='selectCardValidityYear']/option[1]");
    private final SelenideElement selectCardValidityMonth = $x("//select[@id='selectCardValidityMonth']");
    private final SelenideElement selectMonthInValidityMonth = $x("//*[@id='selectCardValidityMonth']/option[1]");
    private final SelenideElement selectEmail = $x("//*[@id='inputEmail']");
    private final SelenideElement selectCardOwnerName = $x("//*[@id='inputCardOwnerName']");
    private final SelenideElement cardIframe = $x("//iframe[contains(@src, 'secure.cardcom')][not(contains(@src, 'pay.google.com'))]");
    private final SelenideElement cardNumber = $x("//input[@type='text'][@id='txtCardNumber']");
    private final SelenideElement cardCvv = $x("//input[@id='txtCvv']");
    private final SelenideElement cardOwnerId = $x("//input[@id='txtCardOwnerID']");
    private final SelenideElement cardOwnerName = $x("//input[@id='txtCardOwnerName']");
    private final SelenideElement cardNumberErrorRequired = $x("//span[@class='message message1'][text()='Credit Card Number Required']");
    private final SelenideElement cardCvvError = $x("//span[@class='message message1'][text()='CVV Required']");
    private final SelenideElement cardOwnerNameError = $x("//span[@class='message message1'][text()='Card owner name required']");
    private final SelenideElement cardOwnerIdError = $x("//span[@class='message message1'][text()='Card Owner id Required']");
    private final SelenideElement invalidCardNumberError = $x("//span[@class='message message1'][text()='Invalid credit card number']");
    private final SelenideElement invalidCardCvvError = $x("//span[@class='message message1'][text()='CVV 3 or 4 numbers only']");


    private SelenideElement getErrorTextAndNotificationWindowText(String text) {
        return $x(String.format("//*[text()='%s']", text));
    }

    public void addPaymentMethodWithInvalidValue(String paymentFirstName, String paymentLastName, String invalidCardNumber, String invalidExpDate, String invalidSecurityCode) {
        addPaymentMethodButton.click();
        getErrorTextAndNotificationWindowText("Please note: A small charge of $0.20 USD will be applied to your payment method for validation purposes. This amount will be immediately credited to your Emotion Logic Hub account.").shouldBe(visible);
        transactionSecurityText.shouldBe(visible);
        transactionSecurityText.shouldHave(text(" Your transaction is secured with SSL encryption."));
        firstNameInput.sendKeys(paymentFirstName);
        lastNameInput.sendKeys(paymentLastName);
        switchTo().frame(0);
        cardNumberInput.shouldBe(visible);
        cardNumberInput.sendKeys(invalidCardNumber);
        switchTo().parentFrame();
        switchTo().frame(1);
        expDateInput.sendKeys(invalidExpDate);
        switchTo().parentFrame();
        switchTo().frame(2);
        securityCodeInput.sendKeys(invalidSecurityCode);
        switchTo().parentFrame();
        saveButton.click();
        if (getErrorTextAndNotificationWindowText("Field data is invalid").is(visible)) {
            switchTo().frame(0);
            cardNumberInput.click();
            switchTo().parentFrame();
            pageTitle.click();
            switchTo().frame(1);
            expDateInput.click();
            switchTo().parentFrame();
            getErrorTextAndNotificationWindowText("Field data is invalid").shouldBe(visible);
            saveButton.click();
        } else if (errorPopup.is(visible)) {
            tryAgainButton.shouldBe(visible);
            tryAgainButton.click();
        }
    }

    public void addPaymentMethodWithInvalidCardNumber( String invalidCardNumber) {
        addPaymentMethodButton.shouldBe(visible).click();
        cardIframe.shouldBe(visible);
        actions().sendKeys(Keys.SPACE).perform();
        switchTo().frame(cardIframe);
        clickAndClear(cardNumber);
        cardNumber.shouldBe(visible).sendKeys(invalidCardNumber);
        processButton.shouldBe(interactable).click();
    }

    public void addPaymentMethodWithInvalidCardCvv( String invalidCardCvv) {
        addPaymentMethodButton.shouldBe(visible).click();
        cardIframe.shouldBe(visible);
        actions().sendKeys(Keys.SPACE).perform();
        switchTo().frame(cardIframe);
        clickAndClear(cardCvv);
        cardCvv.shouldBe(visible).sendKeys(invalidCardCvv);
        processButton.shouldBe(interactable).click();
    }

    public void addPaymentMethodWithInvalidOwnerId( String invalidOwnerId) {
        addPaymentMethodButton.shouldBe(visible).click();
        cardIframe.shouldBe(visible);
        actions().sendKeys(Keys.SPACE).perform();
        switchTo().frame(cardIframe);
        clickAndClear(cardOwnerId);
        cardOwnerId.shouldBe(visible).sendKeys(invalidOwnerId);
        processButton.shouldBe(interactable).click();
    }


//    public void addPaymentMethodWithInvalidValueMy(String paymentFirstName, String invalidCardNumber, String invalidCardOwnerId , String invalidSecurityCode) {
//        addPaymentMethodButton.shouldBe(visible).click();
//        cardIframe.shouldBe(visible);
//        actions().sendKeys(Keys.SPACE).perform();
//        switchTo().frame(cardIframe);
//        clickAndClear(cardNumber);
//        clickAndClear(cardCvv);
//        clickAndClear(cardOwnerId);
//        clickAndClear(cardOwnerName);
//        cardOwnerName.shouldBe(visible).sendKeys(paymentFirstName);
////        lastNameInput.sendKeys(paymentLastName);
//        cardNumber.shouldBe(visible).sendKeys(invalidCardNumber);
//        cardCvv.shouldBe(visible).sendKeys(invalidSecurityCode);
//        cardOwnerId.shouldBe(visible).sendKeys(invalidCardOwnerId);
//        processButton.shouldBe(visible).click();
//    }

    public void checkErrorTextUnderInputs() {
        getErrorTextAndNotificationWindowText("Field data is invalid").shouldBe(visible);
    }

    //prev. name: addPaymentMethodWithEmptyFields
    public void clearPaymentMethodFields() {
        addPaymentMethodButton.click();
        clickAndClear(firstNameInput);
        clickAndClear(lastNameInput);
        switchTo().frame(0);
        clickAndClear(cardNumberInput);
        switchTo().parentFrame();
        switchTo().frame(1);
        clickAndClear(expDateInput);
        switchTo().parentFrame();
        switchTo().frame(2);
        clickAndClear(securityCodeInput);
        switchTo().parentFrame();
        saveButton.click();
    }

    public void checkFieldsAreRequired() {
        cardNumberErrorRequired.shouldBe(visible);
        cardCvvError.shouldBe(visible);
        cardOwnerNameError.shouldBe(visible);
        cardOwnerIdError.shouldBe(visible);
        switchTo().defaultContent();
    }

    public void checkCardNumberError() {
        invalidCardNumberError.shouldBe(visible);
    }

    public void checkCardCvvError() {
        invalidCardCvvError.shouldBe(visible);
    }

    public void clearCardFields() {
        addPaymentMethodButton.shouldBe(visible).click();
        cardIframe.shouldBe(visible);
        actions().sendKeys(Keys.SPACE).perform();
        switchTo().frame(cardIframe);
        clickAndClear(cardNumber);
        clickAndClear(cardCvv);
        clickAndClear(cardOwnerId);
        clickAndClear(cardOwnerName);
        actions().moveToElement(processButton).perform();
        processButton.shouldBe(interactable).click();
    }

//    ElementsCollection expDateYearList = $$("select#validityYear option");
//    ElementsCollection expDateMonthList = $$("select#validityMonth option");
//
//    private final SelenideElement emailAvivInput = $x("//input[@name='name']");
//    private final SelenideElement nameAvivInput = $x("(//input[@name='name'])[2]");
    private final SelenideElement preloader = $x("//div[@id='page_data']//div[4]");

//    public void addPaymentMethod(String firstName, String lastName, String cardNumber, String expDate, String cvv) {
//        addPaymentMethodButton.click();
//        firstNameInput.sendKeys(firstName);
//        lastNameInput.sendKeys(lastName);
//        switchTo().frame(0);
//        if (cardNumberInput.is(disappear)) {
//            refresh();
//            addPaymentMethodButton.click();
//            firstNameInput.sendKeys(firstName);
//            lastNameInput.sendKeys(lastName);
//            switchTo().frame(0);
//            cardNumberInput.sendKeys(cardNumber);
//            switchTo().parentFrame();
//        } else if (cardNumberInput.is(visible)) {
//            cardNumberInput.sendKeys(cardNumber);
//            switchTo().parentFrame();
//        }
//        switchTo().frame(1);
//        expDateInput.sendKeys(expDate);
//        switchTo().parentFrame();
//        switchTo().frame(2);
//        securityCodeInput.sendKeys(cvv);
//        switchTo().parentFrame();
//        saveButton.click();
//        if (errorText.is(visible)) {
//            firstNameInput.click();
//            pageTitle.click();
//            saveButton.click();
//        } else if (preloader.is(visible)) {
//            primaryCardContentBlock.shouldBe(visible);
//        } else if (preloader.is(hidden)) {
//            saveButton.click();
//            preloader.shouldBe(visible);
//        }
//        primaryCardContentBlock.shouldBe(visible);
//    }

    private final  SelenideElement yearField = $x("//select[@id='selectCardValidityYear']");
    private final  SelenideElement monthField = $x("//select[@id='selectCardValidityMonth']");
    private final  SelenideElement cardOwnerNameField = $x("//input[@id='inputCardOwnerName']");
    private final  SelenideElement cardOwnerIdField = $x("//input[@id='inputCardTZ']");
    public void addCreditCard(){
            addPaymentMethodButton.shouldBe(visible).click();
            cardIframe.shouldBe(visible, Duration.ofSeconds(7));
            actions().sendKeys(Keys.SPACE).perform();
            switchTo().frame(cardIframe);
            yearField.shouldBe(visible).selectOption("2026");;
            monthField.shouldBe(visible).selectOption("8");
            cardOwnerNameField.shouldBe(visible).sendKeys("Test QA");
            cardOwnerIdField.shouldBe(visible).sendKeys("0912394");
            processButton.shouldBe(interactable).click();
            switchTo().defaultContent();
            primaryCardContentBlock.shouldBe(visible, Duration.ofSeconds(10));
    }

    public void addCreditCardMy(String invoiceDetailsName, String cardOwnerName) {
        addPaymentMethodButton.shouldBe(visible).click();
        iframeID.shouldBe(visible, Duration.ofSeconds(5));
        switchTo().frame(iframeID);
        firstNameInput.shouldBe(visible).sendKeys(invoiceDetailsName);
        actions().moveToElement(selectEmail).perform();
        selectCardValidityYear.shouldBe(visible).click();
        selectYearInValidyYear.shouldBe(visible).click();
        selectCardValidityMonth.shouldBe(visible).click();
        selectMonthInValidityMonth.shouldBe(visible).click();
        selectCardOwnerName.shouldBe(visible).sendKeys(cardOwnerName);






        actions().sendKeys(Keys.SPACE).perform();
        processButton.shouldBe(visible).click();
        switchTo().defaultContent();
        Configuration.timeout = 20000;
        primaryCardContentBlock.shouldBe(visible);
    }

    public void addPrimaryPaymentMethodWithValidValue(String paymentFirstName, String paymentLastName, String validCardNumber, String validExpDate, String validSecurityCode) {
        if (firstNameInput.is(disappear)) {
            addPaymentMethodButton.click();
        }
//        getErrorTextAndNotificationWindowText("Please note: A small charge of $0.20 USD will be applied to your payment method for validation purposes.
//        This amount will be immediately credited to your Emotion Logic Hub account.").shouldBe(visible);
        sleep(7000);
        switchTo().frame(iframeID);
        firstNameInput.sendKeys(paymentFirstName);
        lastNameInput.sendKeys(paymentLastName);
        switchTo().frame(0);
        if (cardNumberInput.is(disappear)){
            refresh();
            addPaymentMethodButton.click();
            firstNameInput.sendKeys(paymentFirstName);
            lastNameInput.sendKeys(paymentLastName);
            switchTo().frame(0);
        }
        cardNumberInput.shouldBe(visible);
        cardNumberInput.sendKeys(validCardNumber);
        switchTo().parentFrame();
        switchTo().frame(1);
        expDateInput.sendKeys(validExpDate);
        switchTo().parentFrame();
        switchTo().frame(2);
        securityCodeInput.sendKeys(validSecurityCode);
        switchTo().parentFrame();
        saveButton.click();
        if (getErrorTextAndNotificationWindowText("Field data is invalid").is(visible)) {
            switchTo().frame(0);
            cardNumberInput.click();
            switchTo().parentFrame();
            pageTitle.click();
            switchTo().frame(1);
            expDateInput.click();
            switchTo().parentFrame();
            getErrorTextAndNotificationWindowText("Field data is invalid").shouldNotBe(visible);
            saveButton.click();
        }
        if (primaryCardContentBlock.is(disappear)) {
            saveButton.click();
        }
        primaryCardContentBlock.shouldBe(visible);
    }

    public void checkCardIsCreated() {
        setPrimaryMethodText.shouldNotBe(visible);
        primaryCardContentBlock.shouldBe(visible);
        primaryCardSettings.click();
        setAsPrimaryText.shouldNotBe(visible);
        primaryCloseCardSettingsIcon.click();
        upgradeYourAccountIcon.shouldNotBe(visible);
    }

    public void addBackupPaymentMethodWithValidValue(String backupPaymentFirstName, String backupPaymentLastName,
                                                     String backupValidCardNumber, String backupValidExpDate, String backupValidSecurityCode) {
        addPaymentMethodButton.click();
        firstNameInput.sendKeys(backupPaymentFirstName);
        lastNameInput.sendKeys(backupPaymentLastName);
        switchTo().frame(0);
        cardNumberInput.sendKeys(backupValidCardNumber);
        switchTo().parentFrame();
        switchTo().frame(1);
        expDateInput.sendKeys(backupValidExpDate);
        switchTo().parentFrame();
        switchTo().frame(2);
        securityCodeInput.sendKeys(backupValidSecurityCode);
        switchTo().parentFrame();
        saveButton.doubleClick();
    }

    public void checkBackUpCardIsCreated() {
        setBackupMethodText.shouldNotBe(visible);
        backupCardContentBlock.shouldBe(visible);
        backupCardSettings.click();
        setAsPrimaryText.shouldBe(visible);
        backupCloseCardSettingsIcon.click();
    }

    public void setCardAsPrimary() {
        backupCardSettings.click();
        setCardAsPrimaryCheckbox.click();
    }

    public void enableAutoRechargeSwitchButton() {
        autoRechargeSettings.click();
        savePreferencesButton.click();
        paymentMethods.click();
        autoRechargeSettings.click();
        autoRechargeSwitchButton.click();
        savePreferencesButton.click();
        notificationPopup.shouldHave(text("Settings Updated"));
        notificationPopup.shouldBe(disappear);
        autoRechargeSwitchButton.click();
        savePreferencesButton.click();
        notificationPopup.shouldHave(text("Settings Updated"));
        autoRechargeRecommendedBlock.shouldBe(visible);
        paymentMethods.click();
        autoRechargeSettings.click();
        enableCreditsAutoRechargeText.shouldBe(visible);
        paymentMethods.click();
    }

    public void deleteCreatedCards(String approveAction) {
        if (autoRechargeText.is(visible)) {
            paymentMethods.click();
        }
        while (primaryCardContentBlock.is(visible)) {
            primaryCardSettings.click();
            removeButton.click();
            actionModalWindow.shouldBe(visible);
            if (actionApproveInput.is(visible)) {
                actionApproveInput.click();
                actionApproveInput.sendKeys(approveAction);
                applyButton.click();
                break;
            }
            applyButton.click();
        }
        //primaryCardContentBlock.shouldNotBe(visible);
    }

    public void checkUpgradeAccountIcon() {
        upgradeYourAccountIcon.shouldBe(visible);
    }

    public void openAutoRechargeSettings() {
        autoRechargeSettings.click();
        autoRechargeText.shouldBe(visible);
    }

    public void saveAutoRechargeFieldsAsEmpty() {
        clickAndClear(balanceIsBelowInput);
        clickAndClear(topUpMyCreditsInput);
        savePreferencesButton.click();
    }

    public void fillAutoRechargeFieldsWithInvalidValue(String invalidBalanceBelow, String invalidTopupMyCredits) {
        clickAndClear(balanceIsBelowInput);
        balanceIsBelowInput.sendKeys(invalidBalanceBelow);
        clickAndClear(topUpMyCreditsInput);
        topUpMyCreditsInput.sendKeys(invalidTopupMyCredits);
        savePreferencesButton.click();
    }

    public void checkAutoRechargeErrorText() {
        getErrorTextAndNotificationWindowText("The value should be between 20 and 100").shouldBe(visible);
        getErrorTextAndNotificationWindowText("The value should be between 70 and 1000").shouldBe(visible);
    }

    public void fillAutoRechargeFieldsWithValidValue(String validBalanceBelow, String validTopupMyCredits) {
        clickAndClear(balanceIsBelowInput);
        balanceIsBelowInput.sendKeys(validBalanceBelow);
        clickAndClear(topUpMyCreditsInput);
        topUpMyCreditsInput.sendKeys(validTopupMyCredits);
        savePreferencesButton.click();
        clickAndClear(balanceIsBelowInput);
        balanceIsBelowInput.sendKeys("21");
        topUpMyCreditsText.shouldHave(text("Set an amount between $71 to $1000"));
        clickAndClear(balanceIsBelowInput);
        balanceIsBelowInput.sendKeys(validBalanceBelow);
        savePreferencesButton.click();
    }

    public void checkDataIsSavedSuccess() {
        notificationPopup.shouldBe(visible);
        notificationPopup.shouldHave(text("Settings Updated"));
    }

    public void fillAutoRechargeNotificationsEmailField(String notificationsEmail) {
        clickAndClear(notificationEmailInput);
        notificationEmailInput.sendKeys(notificationsEmail);
        savePreferencesButton.click();
        notificationPopup.shouldBe(visible);
        notificationPopup.shouldHave(text("Settings Updated"));
    }

    public void checkNotificationsEmailErrorTextAfterClearField() {
        notificationPopup.shouldNotBe(visible);
        clickAndClear(notificationEmailInput);
        notificationEmailInput.shouldBe(empty);
        lowBalanceNotificationsSwitchButton.click();
        savePreferencesButton.click();
        getErrorTextAndNotificationWindowText("This field is required!").shouldBe(visible);
        notificationPopup.shouldNotBe(visible);
    }

    public void checkBuyCreditsIconPopupWithPaymentMethod() {
        buyCreditsIcon.click();
        followingPaymentMethodText.shouldBe(visible);
        followingPaymentMethodText.shouldHave(text("This purchase will be charged to the following payment method:"));
        purchaseCreditsPopupCloseIcon.click();
    }

    public void checkCardsSvgLogos() {
        americanExpressCardLogo.shouldBe(visible);
        unionPayCardLogo.shouldBe(visible);
        discoverCardLogo.shouldBe(visible);
        jcbCardLogo.shouldBe(visible);
    }

    public void checkAutoRechargeSwitchButtonIsDisabled() {
        disabledAutoRechargeSwitchButton.shouldBe(visible);
        disabledAttentionText
                .shouldBe(visible)
                .shouldHave(text("To enable this option please submit your payment method."));
    }

    public void checkLowBalanceNotificationSwitchButtonIsDisabled() {
        disabledLowBalanceNotificationsSwitchButton.shouldBe(visible);
        disabledAttentionText
                .shouldBe(visible)
                .shouldHave(text("To enable this option please submit your payment method."));
    }

    public void checkAutoRechargeValue() {
        clickAndClear(balanceIsBelowInput);
        balanceIsBelowInput.sendKeys("21");
        topUpMyCreditsText.shouldHave(text("Set an amount between $71 to $1000"));
    }

    public void checkErrorPopup() {
        if (errorPopup.is(disappear)) {
            saveButton.click();
        }
        actionModalWindow
                .shouldBe(visible)
                .shouldHave(text("Oh no! "));
        tryAgainButton.click();
    }

    public void checkingCardTextRow() {
        noCardTextRow
                .shouldBe(visible)
                .shouldHave(text(" Add a payment method for a 10% discount on Emotion Logic services"));
        if (noCardTextRow.is(disappear)) {
            primaryCardContentBlock.shouldBe(visible);
        }
    }

    public void checkingRecommendedBlocks() {
        primaryMethodRecommendedBlock
                .shouldBe(visible)
                .shouldHave(text("Recommended"))
                .shouldHave(text("Set your primary payment method"))
                .shouldHave(text("Your credits purchases will be charged to this payment method."));
        if (primaryMethodRecommendedBlock.is(disappear)) {
            primaryCardContentBlock.shouldBe(visible);
        }
        backupMethodRecommendedBlock
                .shouldBe(visible)
                .shouldHave(text("Recommended"))
                .shouldHave(text("Set a backup payment method"))
                .shouldHave(text("The backup payment method is charged only when charging the primary payment method fails."));
        if (backupMethodRecommendedBlock.is(disappear)) {
            backupCardContentBlock.shouldBe(visible);
        }
        autoRechargeRecommendedBlock
                .shouldBe(visible)
                .shouldHave(text("Recommended"))
                .shouldHave(text("Enable credits auto-recharge"))
                .shouldHave(text("Auto-recharge adds credits when credits run low and ensures continuous service at all times."));
    }

    public void movingToOverviewByBreadcrumbs() {
        overviewBreadcrumbs.click();
        pageTitle.shouldHave(text("Overview"));
    }
}
