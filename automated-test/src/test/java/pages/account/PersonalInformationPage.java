package pages.account;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.Keys;

import java.io.File;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;

public class PersonalInformationPage {

    private final SelenideElement closeIconNumberVerification = $x("//div[@class='modal-close']");
    private final SelenideElement accountTools = $x("//div[@class='sidebar__group__header--title'][text()='Account']");
    private final SelenideElement personalInfoModule = $x("//span[normalize-space()='Personal Information']");
    private final SelenideElement accountSidebar = $x("//div[@class='sidebar-content']//div[text()='Account']");
    private final SelenideElement pageTitle = $x("//div[@class='breadcrumbs__title']");
    private final SelenideElement firstNameInput = $x("(//input[@type='text'])[1]");
    private final SelenideElement lastNameInput = $x("(//input[@type='text'])[2]");
    private final SelenideElement jobTitleInput = $x("(//input[@type='text'])[3]");
    private final SelenideElement phoneNumberInput = $x("//input[@class='vti__input']");
    private final SelenideElement officeNumberInput = $x("(//input[@type='number'])[1]");
    private final SelenideElement extNumberInput = $x("(//input[@type='number'])[2]");
    private final SelenideElement countryDropDown = $x("//input[@class='multiselect-search']");
    private final SelenideElement countryClear = $x("//span[@class='multiselect-clear-icon']");
    private final SelenideElement chooseCountryFromListSwitzerland = $x("//span[normalize-space()='Switzerland']");
    private final SelenideElement chooseCountryFromListSweden = $x("//span[normalize-space()='Sweden']");
    private final SelenideElement personalWebPageInput = $x("(//input[@type='text'])[5]");
    private final SelenideElement updateButton = $x("//div[@class='base-btn'][normalize-space()='Update']");
    private final SelenideElement changePassButton = $x("//div[@class='user-change-password mt-4']");
    private final SelenideElement currentPassInput = $x("(//input[@type='password'])[1]");
    private final SelenideElement newPassInput = $x("(//input[@type='password'])[2]");
    private final SelenideElement repeatPassInput = $x("(//input[@type='password'])[3]");
    private final SelenideElement saveButton = $x("//div[@class='base-btn mr-2']");
    private final SelenideElement successPopupWindow = $x("//div[@class='badge-notify-text']");
    private final SelenideElement statusOfUserAccount = $x("//div[@class='user-profile-status']");
    private final SelenideElement disabledUpdateButton = $x("//div[@class='base-btn disabled']");
    private final SelenideElement uploadImageInput = $x("//input[@type='file']");
    private final SelenideElement inputErrorText = $x("//div[text()='This field is required!']");
    private final SelenideElement closeCountryDropDownIcon = $x("//span[@class='multiselect-caret is-open']");
    private final SelenideElement phoneCodeInput = $x("//div[@class='vue-tel-input base-input-container']"); //353 ireland
    private final SelenideElement countryNameInput = $x("//div[text()='Country ']/../..//div[@class='multiselect']"); //ireland
    private final SelenideElement phoneVerificationModalWindow = $x("//div[@class='modal-content phone-verification-modal']");
    private final SelenideElement countryCodeSelector = $x("//div[@aria-label='Country Code Selector']");

    public void openSettingsModule() {
        accountTools.click();
        personalInfoModule.click();
        pageTitle.shouldBe(visible);
        pageTitle.shouldHave(text("Personal Information"));
    }

    public void changePersonalInfo(String firstName, String lastName, String jobTitle, String officeNumber, String extNumber, String webpage) {
        firstNameInput.click();
        firstNameInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        firstNameInput.sendKeys(firstName);
        lastNameInput.click();
        lastNameInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        lastNameInput.sendKeys(lastName);
        jobTitleInput.click();
        jobTitleInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        jobTitleInput.sendKeys(jobTitle);
        officeNumberInput.click();
        officeNumberInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        officeNumberInput.sendKeys(officeNumber);
        extNumberInput.click();
        extNumberInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        extNumberInput.sendKeys(extNumber);
        countryDropDown.click();
        chooseCountryFromListSwitzerland.click();
        personalWebPageInput.click();
        personalWebPageInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        personalWebPageInput.sendKeys(webpage);
    }

    public void changePassword(String currentPass, String newPass, String repeatPass) {
        changePassButton.click();
        currentPassInput.click();
        currentPassInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        currentPassInput.sendKeys(currentPass);
        newPassInput.sendKeys(newPass);
        repeatPassInput.sendKeys(repeatPass);
        saveButton.click();
        updateButton.click();
        countryDropDown.click();
        chooseCountryFromListSweden.click();
        updateButton.click();
    }

    public void checkChanges() {
        successPopupWindow.shouldBe(visible);
        successPopupWindow.shouldHave(text("Personal Information was successfully updated!"));
    }

    public void changePersonalInfoWithEmptyFields() {
        firstNameInput.shouldHave(value("Test"));
        statusOfUserAccount.shouldBe(visible);
        firstNameInput.click();
        firstNameInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        lastNameInput.click();
        lastNameInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        jobTitleInput.click();
        jobTitleInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        officeNumberInput.click();
        officeNumberInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        extNumberInput.click();
        extNumberInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
        countryClear.click();
        closeCountryDropDownIcon.click();
        personalWebPageInput.click();
        personalWebPageInput.sendKeys(Keys.CONTROL+"A", Keys.BACK_SPACE);
    }

    public void checkErrorTextWithEmptyFields() {
        updateButton.click();
        inputErrorText.shouldBe(visible);
    }

    public void uploadProfileImage() {
        uploadImageInput.uploadFile(new File("src/main/resources/top2v.jpg"));
        updateButton.click();
        successPopupWindow.shouldBe(visible);
        successPopupWindow.shouldHave(text("Personal Information was successfully updated!"));
        uploadImageInput.uploadFile(new File("src/main/resources/testImage.jpg"));
        updateButton.click();
        successPopupWindow.shouldBe(visible);
        successPopupWindow.shouldHave(text("Personal Information was successfully updated!"));
    }
}