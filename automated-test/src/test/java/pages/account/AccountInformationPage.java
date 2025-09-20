package pages.account;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.Keys;


import java.io.File;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.refresh;

public class AccountInformationPage {

    private final SelenideElement closeIconNumberVerification = $x("//div[@class='modal-close']");
    private final SelenideElement accountTools = $x("//div[@class='sidebar__group__header--title'][text()='Account']");
    private final SelenideElement accountInfoModule = $x("//a[normalize-space()='Account Information']");
    private final SelenideElement pageTitle = $x("//div[@class='breadcrumbs__title']");
    private final SelenideElement companyNameInput = $x("//div[text()='Company Name ']/../..//input[@class='base-input-control']");
    private final SelenideElement companyWebsiteInput = $x("//div[text()='Company Website ']/../..//input[@class='base-input-control']");
    private final SelenideElement vatTaxIdInput = $x("//div[text()='VAT/TAX ID ']/../..//input[@class='base-input-control']");
    private final SelenideElement phoneNumberInput = $x("(//input[@type='text'])[4]");
    private final SelenideElement notificationsEmailInput = $x("//div[text()='Notifications Email ']/../..//input[@class='base-input-control']");
    private final SelenideElement invoicesEmailInput = $x("//div[text()='Invoices Email ']/../..//input[@class='base-input-control']");
    private final SelenideElement dateFormatDropDown = $x("//div[text()='Date Format ']/../..//div[@aria-owns='multiselect-options']");
    private final SelenideElement dateFormatDdMm = $x("//li[@id='multiselect-option-DD/MM/YYYY']");
    private final SelenideElement dateFormatMmDd = $x("//li[@id='multiselect-option-MM/DD/YYYY']");
    private final SelenideElement countryDropDown = $x("//div[text()='Country ']/../..//div[@aria-owns='multiselect-options']");
    private final SelenideElement countryDdSweden = $x("//div[@class='multiselect-dropdown']//li[@id='multiselect-option-SE']");
    private final SelenideElement countryDdSwitzerland = $x("//div[@class='multiselect-dropdown']//li[@id='multiselect-option-CH']");
    private final SelenideElement provinceInput = $x("//div[text()='State/Province ']/../..//input[@class='base-input-control']");
    private final SelenideElement cityInput = $x("//div[text()='City ']/../..//input[@class='base-input-control']");
    private final SelenideElement streetAddressInput = $x("//div[text()='Street Address ']/../..//input[@class='base-input-control']");
    private final SelenideElement zipCodeInput = $x("//div[text()='Zip Code ']/../..//input[@class='base-input-control']");
    private final SelenideElement billingEmailInput = $x("//div[text()='Billing Email ']/../..//input[@class='base-input-control']");
    private final SelenideElement updateButton = $x("//div[text()='Update']");
    private final SelenideElement notifyWindow = $x("//div[@class='badge-notify-text']");
    private final SelenideElement secondNotifyWindow = $x("//body/div[@id='app']/div[2]/div[1]");
    private final SelenideElement errorText = $x("//div[@class='base-input-error-text']");
    private final SelenideElement invoicesEmailErrorText = $x("(//div[@class='base-input-error-text'])[2]");
    private final SelenideElement uploadOrganizationImageInput = $x("//input[@type='file']");
    private final SelenideElement organizationProfileImage = $x("//div[@class='user-org-picture']");
    private final SelenideElement changePhoneNumberButton = $x("//div[@class='link-btn']");
    private final SelenideElement mainContactPhoneNumberInputName = $x("//div[normalize-space()='Main Contact Phone Number']");

    private SelenideElement getNotificationWindow(String text) {
        return $x(String.format("//*[text()='%s']", text));
    }

    public void openOrganizationInfo() {
        accountTools.click();
        accountInfoModule.click();
        pageTitle.shouldBe(visible);
        pageTitle.shouldHave(text("Account Information"));
    }

    public void changeCompanyDetails(String companyName, String webpage, String vatTaxId, String notificationsEmail, String invoicesEmail, String province, String city, String streetAddress, String zipCode, String billingEmail) {
        mainContactPhoneNumberInputName.shouldHave(text("Main Contact Phone Number "));
        companyNameInput.click();
        companyNameInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        companyNameInput.sendKeys(companyName);
        companyWebsiteInput.click();
        companyWebsiteInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        companyWebsiteInput.sendKeys(webpage);
        vatTaxIdInput.click();
        vatTaxIdInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        vatTaxIdInput.sendKeys(vatTaxId);
        changePhoneNumberButton.shouldBe(visible);
        changePhoneNumberButton.click();
        closeIconNumberVerification.shouldBe(visible);
        closeIconNumberVerification.click();
        notificationsEmailInput.click();
        notificationsEmailInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        notificationsEmailInput.sendKeys(notificationsEmail);
        invoicesEmailInput.click();
        invoicesEmailInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        invoicesEmailInput.sendKeys(invoicesEmail);
        dateFormatDropDown.click();
        dateFormatMmDd.click();
        countryDropDown.click();
        countryDdSwitzerland.click();
        provinceInput.click();
        provinceInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        provinceInput.sendKeys(province);
        cityInput.click();
        cityInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        cityInput.sendKeys(city);
        streetAddressInput.click();
        streetAddressInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        streetAddressInput.sendKeys(streetAddress);
        zipCodeInput.click();
        zipCodeInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        zipCodeInput.sendKeys(zipCode);
        billingEmailInput.click();
        billingEmailInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        billingEmailInput.sendKeys(billingEmail);
        updateButton.click();
        dateFormatDropDown.click();
        dateFormatDdMm.click();
        countryDropDown.click();
        countryDdSweden.click();
        updateButton.click();
    }

    public void checkErrorText() {
        errorText.shouldBe(visible);
        getNotificationWindow("This field is required!").shouldBe(visible);
    }

    public void checkSetChangesSuccessfully() {
        notifyWindow.shouldBe(visible);
        notifyWindow.shouldHave(text("Account Information was successfully updated!"));
    }

    public void changeOrgNameWithEmptyField() {
        companyNameInput.click();
        companyNameInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        updateButton.scrollIntoView(false);
        updateButton.click();
    }

    public void changeCompanyWebsiteWithEmptyField() {
        companyWebsiteInput.click();
        companyWebsiteInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        updateButton.scrollIntoView(false);
        updateButton.click();
    }

    public void changeVatTaxIdWithEmptyField() {
        vatTaxIdInput.click();
        vatTaxIdInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        updateButton.scrollIntoView(false);
        updateButton.click();
    }

    public void changeNotificationsEmailWithEmptyField() {
        notificationsEmailInput.click();
        notificationsEmailInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        updateButton.scrollIntoView(false);
        updateButton.click();
    }

    public void changeInvoicesEmailWithEmptyField() {
        invoicesEmailInput.click();
        invoicesEmailInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        updateButton.scrollIntoView(false);
        updateButton.click();
    }

    public void changeZipCodeWithEmptyField() {
        zipCodeInput.click();
        zipCodeInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        updateButton.scrollIntoView(false);
        updateButton.click();
    }

    public void changeCityWithEmptyField() {
        cityInput.click();
        cityInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        updateButton.scrollIntoView(false);
        updateButton.click();
    }

    public void changeProvinceWithEmptyField() {
        provinceInput.click();
        provinceInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        updateButton.scrollIntoView(false);
        updateButton.click();
    }

    public void changeStreetAddressWithEmptyField() {
        streetAddressInput.click();
        streetAddressInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        updateButton.scrollIntoView(false);
        updateButton.click();
    }

    public void fillInvalidEmailIntoNotificationsAndInvoicesInputs(String invalidNotificationsEmail, String invalidInvoicesEmail) {
        notificationsEmailInput.click();
        notificationsEmailInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        notificationsEmailInput.sendKeys(invalidNotificationsEmail);
        invoicesEmailInput.click();
        invoicesEmailInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        invoicesEmailInput.sendKeys(invalidInvoicesEmail);
        updateButton.click();
        if (notifyWindow.isDisplayed()) {
            notificationsEmailInput.click();
            notificationsEmailInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
            notificationsEmailInput.sendKeys(invalidNotificationsEmail);
            invoicesEmailInput.click();
            invoicesEmailInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
            invoicesEmailInput.sendKeys(invalidInvoicesEmail);
            updateButton.click();
        }
    }

    public void checkInvalidEmailsInNotificationsAndInvoicesInputs() {
        errorText.shouldBe(visible);
        errorText.shouldHave(text("The field has invalid value!"));
        invoicesEmailErrorText.shouldBe(visible);
        invoicesEmailErrorText.shouldHave(text("The field has invalid value!"));
    }

    public void uploadNewOrganizationImage() {
        uploadOrganizationImageInput.uploadFile(new File("src/main/resources/top2v.jpg"));
        updateButton.click();
        notifyWindow.shouldBe(visible);
        notifyWindow.shouldHave(text("Account Information was successfully updated!"));
    }

    public void uploadOldOrganizationImage() {
        uploadOrganizationImageInput.uploadFile(new File("src/main/resources/testImage.jpg"));
        updateButton.click();
        notifyWindow.shouldBe(visible);
        notifyWindow.shouldHave(text("Account Information was successfully updated!"));
        refresh();
        organizationProfileImage.shouldBe(visible);
    }
}