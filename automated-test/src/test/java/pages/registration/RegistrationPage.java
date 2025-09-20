package pages.registration;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.Keys;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.switchTo;

public class RegistrationPage {

    private final SelenideElement registerButton = $x("//div[@class='link-btn register-button']");
    private final SelenideElement firstNameInput = $x("(//input[@type='text'])[1]");
    private final SelenideElement lastNameInput = $x("(//input[@type='text'])[2]");
    private final SelenideElement emailInput = $x("(//input[@type='text'])[3]");
//    private final SelenideElement phoneNumberInput = $x("//input[@class='vti__input']");
//    private final SelenideElement countryInput = $x("//input[@class='multiselect-search']");
    private final SelenideElement organizationNameInput = $x("(//input[@type='text'])[4]");
    private final SelenideElement termsCheckbox = $x("//span[@class='base-checkbox-checkmark base-checkbox-checkmark-mr']");
    private final SelenideElement createAccountButton = $x("//div[@class='base-btn w-100 mb-3']");
    private final SelenideElement invalidEmailText = $x("//div[@class='base-input-error-text']");
    private final SelenideElement textEmailSend = $x("//div[@class='main-input-group-title']");
    private final SelenideElement captchaCheckBox = $x("//div[@class='recaptcha-checkbox-border']");
    private final SelenideElement firstNameText = $x("(//div[@class='base-input-label'])[1]");
    private final SelenideElement lastNameText = $x("(//div[@class='base-input-label'])[2]");
    private final SelenideElement emailText = $x("(//div[@class='base-input-label'])[3]");
    private final SelenideElement organizationText = $x("(//div[@class='base-input-label'])[4]");

    public void register(String firstName, String lastName, String email, String orgName) {
        registerButton.click();
        firstNameInput.sendKeys(firstName);
        lastNameInput.sendKeys(lastName);
        emailInput.sendKeys(email);
//        phoneNumberInput.sendKeys(phoneNumber);
//        countryInput.sendKeys(country);
//        countryInput.sendKeys(Keys.ENTER, Keys.ENTER);
        organizationNameInput.sendKeys(orgName);
        termsCheckbox.click();
        switchTo().frame(0);
        captchaCheckBox.click();
        switchTo().parentFrame();
//        createAccountButton.click();
    }

    public void checkInvalidEmailText() {
        invalidEmailText.shouldBe(visible);
        invalidEmailText.shouldHave(text("User already registered, forgot password?"));
    }

    public void checkTextAfterRedirect() {
        textEmailSend.shouldBe(visible);
        textEmailSend.shouldHave(text("Welcome aboard!"));
    }

    public void checkNameOfInputs() {
        firstNameText.shouldBe(visible);
        firstNameText.shouldHave(text("First Name "));
        lastNameText.shouldBe(visible);
        lastNameText.shouldHave(text("Last Name "));
        emailText.shouldBe(visible);
        emailText.shouldHave(text("Email "));
        organizationText.shouldBe(visible);
        organizationText.shouldHave(text("Organization Name "));
    }
}