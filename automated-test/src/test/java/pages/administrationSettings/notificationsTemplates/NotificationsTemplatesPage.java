package pages.administrationSettings.notificationsTemplates;

import com.codeborne.selenide.SelenideElement;


import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;

public class NotificationsTemplatesPage {

    private final SelenideElement pageTitle = $x("//div[@class='breadcrumbs__title']");
    private final SelenideElement userList = $x("//div[@class='ml-3'][text()='user']");
    private final SelenideElement templatesList = $x("//div[contains(text(),'templates')]");
    private final SelenideElement creditLimitTemplate = $x("//div[contains(text(),'Credit limit')]");
    private final SelenideElement suspendLimitTemplate = $x("//div[contains(text(),'Suspended limit')]");
    private final SelenideElement welcomLogicTemplate = $x("//div[contains(text(),'Welcome to Emotion Logic Hub!')]");
    private final SelenideElement paymentRequestIssuedTemplate = $x("//div[contains(text(),'Payment request issued')]");
    private final SelenideElement balancePayedSuccessfullyTemplate = $x("//div[contains(text(),'Balance payed successfully')]");
    private final SelenideElement paymentRejectedTemplate = $x("//div[contains(text(),'Payment rejected')]");
    private final SelenideElement accountUpgradedTemplate = $x("//div[contains(text(),'Account upgraded')]");
    private final SelenideElement accountDowngradedTemplate = $x("//div[contains(text(),'Account downgraded')]");
    private final SelenideElement account = $x("//div[contains(text(),'account')]/..//*[@data-name='add.svg']");
    private final SelenideElement balanceAddedDevTemplate = $x("//div[contains(text(),'Balance Added Dev')]");
    private final SelenideElement balanceAddedManualTemplate = $x("//div[contains(text(),'Balance Added Manual')]");
    private final SelenideElement supportedFieldsBlock = $x("//div[@class='base-card base-card-light']");
    private final SelenideElement userFirstNameField = $x("//div[normalize-space()='{{user.firstName}}']");
    private final SelenideElement userLastNameField = $x("//div[normalize-space()='{{user.lastName}}']");
    private final SelenideElement welcomeToHubTemplate = $x("//div[contains(text(),'Welcome to Emotion Logic Hub!')]");
    private final SelenideElement signatureTemplate = $x("//div[@class='d-flex link-btn'][text()='Signature Template']");
    private final SelenideElement billing = $x("//div[contains(text(),'billing')]");

    public void checkCreditLimitTemplate() {
        creditLimitTemplate.click();
        pageTitle.shouldHave(text("Edit Template"));
    }

    public void checkSuspendLimitTemplate() {
        suspendLimitTemplate.click();
        pageTitle.shouldHave(text("Edit Template"));
    }
    public void checkWelcomLogicTemplate() {
        welcomLogicTemplate.click();
        pageTitle.shouldHave(text("Edit Template"));
    }

    public void openBillingTemplates() {
        billing.shouldBe(visible);
        billing.click();
    }

    public void openAccountTemplates() {
        account.shouldBe(visible);
        account.click();
    }

    public void checkPaymentRequestIssuedTemplate() {
        paymentRequestIssuedTemplate.click();
        pageTitle.shouldHave(text("Edit Template"));
    }

    public void checkBalancePayedSuccessfullyTemplate() {
        balancePayedSuccessfullyTemplate.click();
        pageTitle.shouldHave(text("Edit Template"));
    }

    public void checkPaymentRejectedTemplate() {
        paymentRejectedTemplate.click();
        pageTitle.shouldHave(text("Edit Template"));
    }

    public void checkAccountUpgradedTemplate() {
        accountUpgradedTemplate.click();
        pageTitle.shouldHave(text("Edit Template"));
    }

    public void checkAccountDowngradedTemplate() {
        accountDowngradedTemplate.click();
        pageTitle.shouldHave(text("Edit Template"));
    }

    public void checkBalanceAddedDevTemplate() {
        balanceAddedDevTemplate.click();
        pageTitle.shouldHave(text("Edit Template"));
    }

    public void checkBalanceAddedManualTemplate() {
        balanceAddedManualTemplate.click();
        pageTitle.shouldHave(text("Edit Template"));
    }

    public void openUserList() {
        userList.click();
        welcomeToHubTemplate.shouldBe(visible);
    }

    public void openWelcomeToHubTemplate() {
        welcomeToHubTemplate.click();
        supportedFieldsBlock.shouldBe(visible);
    }

    public void checkingSupportedFieldsFirstAndLastName() {
        userFirstNameField.shouldBe(visible);
        userFirstNameField.shouldHave(text("{{user.firstName}}"));
        userLastNameField.shouldBe(visible);
        userLastNameField.shouldHave(text("{{user.lastName}}"));
    }

    public void openTemplatesList() {
        templatesList.click();
        signatureTemplate.shouldBe(visible);
    }

    public void openSignatureTemplate() {
        signatureTemplate.click();
        supportedFieldsBlock.shouldBe(visible);
    }

    public void checkSupportedFields() {
        supportedFieldsBlock
                .shouldHave(text("{{user.firstName}}"))
                .shouldHave(text("{{organizationsOwner.firstName}}"))
                .shouldHave(text("{{organizationsOwner.lastName}}"));
    }
}
