package pages.account;


import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static specs.BaseConstant.RegistrationInformation.*;

public class AccountUsersPage {
    private final SelenideElement accountTools = $x("//div[@class='sidebar__group__header--title'][text()='Account']");
    private final SelenideElement accountInfoModule = $x("//a[normalize-space()='Account Users']");
    private final SelenideElement pageTitle = $x("//div[@class='breadcrumbs__title']");
    private final SelenideElement firstRowInTheListOfUsers = $x("//*[@id=\"page_data\"]/div/div[2]/div[2]/div[1]/table/tbody/tr");
    private final SelenideElement secondRowInTheListOfUsers = $x("//*[@id=\"page_data\"]/div/div[2]/div[2]/div[1]/table/tbody/tr[2]");
    private final SelenideElement inviteNewUserButton = $x("//div[@class='base-btn base-btn-add']");
    private final SelenideElement emailField = $x("//div[@class='base-input-label'][contains(text(), 'Email ')]/../..//label//input");
    private final SelenideElement firstNameField = $x("//div[@class='base-input-label'][contains(text(), 'First Name ')]/../..//label//input");
    private final SelenideElement surnameNameField = $x("//div[@class='base-input-label'][contains(text(), 'Surname ')]/../..//label//input");
    private final SelenideElement rolesDropDown = $x("//div[@class='base-dropdown-container scroll-transparent p-icon-0']/div");
    private final SelenideElement countryDropDown = $x("//div[@class='base-dropdown-container scroll-transparent p-icon-0 can-clear']/div");
    private final SelenideElement organizationUserInDropDown = $x("//li[@id='multiselect-option-organization_user']");
    private final SelenideElement belarusInDropDown = $x("//li[@id='multiselect-option-BY']");
    private final SelenideElement saveButton = $x("//div[@class='base-btn mr-2']");
    private final SelenideElement lastUserInAccountUsersTable = $x("//tbody[@class='position-relative']//tr[last()]");
    private final SelenideElement deleteLastUserInAccountUsersTable = $x("//tbody[@class='position-relative']//tr[last()]//div[@class='d-flex flex-nowrap justify-content-end']/div[last()]");
    private final SelenideElement fieldToTypeIUnderstand = $x("//div[@class='base-input']//input");
    private final SelenideElement userAlreadyRegister = $x("//div[@class='base-input-error']");

    public void checkUserAlreadyRegisterError() {
        userAlreadyRegister.shouldBe(visible);
        userAlreadyRegister.shouldHave(text("User already registered"));
    }

    public void deleteLastUserInAccountUsersTable() {
        deleteLastUserInAccountUsersTable.shouldBe(visible).click();
        fieldToTypeIUnderstand.shouldBe(visible).sendKeys("I understand");
        saveButton.shouldBe(visible).click();
    }

    public void chooseUserRole() {
        rolesDropDown.shouldBe(visible).click();
        organizationUserInDropDown.shouldBe(visible).click();
    }

    public void chooseUserCountry() {
        countryDropDown.shouldBe(visible).click();
        belarusInDropDown.shouldBe(visible).click();
    }

    public void clickSaveButton() {
        saveButton.shouldBe(visible).click();
    }

    public void clickInviteNewUserButton() {
        inviteNewUserButton.shouldBe(visible).click();
    }

    public void fillEmailFieldByNonExistingEmail() {
        emailField.shouldBe(visible).sendKeys(NON_EXIST_EMAIL);
    }

    public void fillEmailFieldByExistingEmail() {
        emailField.shouldBe(visible).sendKeys(VIKTOR_EXIST_EMAIL);
    }

    public void fillFirstNameField() {
        firstNameField.shouldBe(visible).sendKeys(FIRST_NAME);
    }

    public void fillSurnameField() {
        surnameNameField.shouldBe(visible).sendKeys(LAST_NAME);
    }

    public void openOrganizationInfo() {
        accountTools.click();
        accountInfoModule.click();
        pageTitle.shouldBe(visible);
        pageTitle.shouldHave(text("Account Users"));
    }

    public void checkEmail(String email) {
        firstRowInTheListOfUsers.shouldHave(text(email));
        secondRowInTheListOfUsers.shouldNotBe(visible);
    }
}
