package pages.billing;

import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selenide.switchTo;
import static utils.CustomFramework.clickAndClear;

public class OverviewPage {

    private final SelenideElement buyCreditsButton = $x("//div[text()='Buy Credits ']");
    private final SelenideElement paymentAmountField = $x("//div[@class='modal modal-become-visible']//input"); //(//input[@type='number'])[2]
    private final SelenideElement purchaseCreditsButton = $x("//div[@class='base-btn mt-2 w-100'][text()='Purchase Credits']");
    private final SelenideElement thankYouButton = $x("//div[text()='Thank you']");
    private final SelenideElement buyCreditsFirstNameInput = $x("//div[text()='First Name ']/../..//input[@type='text']");
    private final SelenideElement buyCreditsLastNameInput = $x("//div[text()='Last Name ']/../..//input[@type='text']");
    private final SelenideElement buyCreditsNumberInput = $x("//input[@id='ccn']");
    private final SelenideElement buyCreditsExpDateInput = $x("//input[@id='exp']");
    private final SelenideElement buyCreditsSecurityCodeInput = $x("//input[@id='cvv']");
    private final SelenideElement paymentSettingsButton = $x("//div[text()='Payment Settings ']");
    private final SelenideElement buyCreditsSaveButton = $x("//div[@class='base-btn mt-2 mr-auto ml-auto w-auto purchase-button']");
    private final SelenideElement downloadUsageReportButton = $x("//div[text()='Download Usage Report ']");
    private final SelenideElement chooseReportDateRangeInput = $x("(//div[@class='dp__input_wrap'])[1]");
    private final SelenideElement firstDayOfMonth = $x("//div[@class='dp__cell_inner dp__pointer dp--past'][(text()='1')]"); //div[@class='dp__cell_inner dp__pointer dp__date_hover'][normalize-space()='1']
    private final SelenideElement dateSelectButton = $x("//button[@class='dp__action_button dp__action_select']");
    private final SelenideElement billingOverviewDashboardFrame = $x("//div[@class='dashboard-frame payment']"); //(//div[@class='dashboard-frame'])[1]
    private final SelenideElement paymentPurchaseCreditSaveButton = $x("//div[@class='base-btn w-100']//span[text()='Save']");
    //private final SelenideElement paymentPurchaseCreditSaveButton = $x("//div[@class='base-btn mt-2 w-100']");
    private final SelenideElement processButton = $x("//div[@class='buttonDiv']");
    private final SelenideElement cardIframe = $x("//iframe[contains(@src, 'secure.cardcom')][not(contains(@src, 'pay.google.com'))]");
    private final SelenideElement modalWindowPaymentSuccessful = $x("//div[@class='modal-content form']");

    public SelenideElement getNotifyWindowAndErrorText(String text) {
        return $x(String.format("//*[text()='%s']", text));
    }

    public void checkPurchaseCreditsWithCard(String paymentAmount) {
        buyCreditsButton.click();
        clickAndClear(paymentAmountField);
        paymentAmountField.sendKeys(paymentAmount);
        purchaseCreditsButton.click();
        thankYouButton.shouldBe(visible);
        thankYouButton.click();
    }

    public void sendPaymentAmount(String paymentAmount) {
        buyCreditsButton.click();
        clickAndClear(paymentAmountField);
        paymentAmountField.sendKeys(paymentAmount);
        purchaseCreditsButton.shouldBe(visible).click();
    }

    public void makingPaymentByCard() {
        //switchTo().frame(cardIframe);
        processButton.shouldBe(visible).click();
        //switchTo().defaultContent();
    }

    public void fillPaymentFields(String paymentFirstName, String paymentLastName, String validCardNumber, String validExpDate, String validSecurityCode) {
        buyCreditsFirstNameInput.sendKeys(paymentFirstName);
        buyCreditsLastNameInput.sendKeys(paymentLastName);
        switchTo().frame(0);
        buyCreditsNumberInput.sendKeys(validCardNumber);
        switchTo().parentFrame();
        switchTo().frame(1);
        buyCreditsExpDateInput.sendKeys(validExpDate);
        switchTo().parentFrame();
        switchTo().frame(2);
        buyCreditsSecurityCodeInput.sendKeys(validSecurityCode);
        switchTo().parentFrame();
        buyCreditsSaveButton.shouldHave(text("Save"));
        buyCreditsSaveButton.doubleClick();
        thankYouButton.shouldBe(visible);
        thankYouButton.click();
    }

    public void downloadUsageReportWithNoDateRange() {
        downloadUsageReportButton.shouldBe(visible);
        downloadUsageReportButton.click();
    }

    public void checkErrorTextInDateRange() {
        getNotifyWindowAndErrorText("Please select a date range for the report").shouldBe(visible);
    }

    public void downloadUsageReportWithoutTransactions() {
        chooseReportDateRangeInput.click();
        firstDayOfMonth.doubleClick();
        dateSelectButton.click();
        downloadUsageReportButton.click();
    }

    public void checkNotificationWindow() {
        getNotifyWindowAndErrorText("No transactions for the selected date range").shouldBe(visible);
    }

    public void checkingBillingOverviewDashboardFrame() {
        billingOverviewDashboardFrame.shouldBe(visible);
        billingOverviewDashboardFrame.shouldHave(text("Billing Overview"));
        paymentSettingsButton.shouldBe(visible);
        buyCreditsButton.shouldBe(visible);
    }

    public void checkPaymentSuccessModalWindow() {
        modalWindowPaymentSuccessful.shouldBe(exist, Duration.ofSeconds(10));
        thankYouButton.shouldBe(visible).click();
    }
}
