package pages.login;

import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;


public class LoginPage {

    private final SelenideElement emailInput = $x("//input[@type='text']");
    private final SelenideElement passwordInput = $x("//input[@type='password']");
    private final SelenideElement loginButton = $x("//div[text()='Login']");
    private final SelenideElement errorText = $x("//div[@class='base-input-error']");
    private final SelenideElement logoutIcon = $x("//div[@class='user-icon-container user-logout']");
    private final SelenideElement closeIconNumberVerification = $x("//div[@class='header']//div[@class='modal-close']//*[name()='svg']");
    private final SelenideElement forgotPasswordButton = $x("//div[@class='link-btn forgot-password']");
    private final SelenideElement backToLoginButton = $x("//a[normalize-space()='Back to Login']");
    private final SelenideElement mainBlockTitle = $x("//div[@class='main-input-group-title']");
    private final SelenideElement forgotPasswordText = $x("//div[@class='main-input-group-text']");
    private final SelenideElement sendButton = $x("//div[text()='Send']");
    private final SelenideElement notificationPopup = $x("//body/div[@id='app']/div[1]/div[1]");
    private final SelenideElement lvaTeachResearchedByBlock = $x("//div[@class='trust']");
    private final SelenideElement havingTroubleButton = $x("//div[text()='Having trouble logging in?']");//div[@class='analyze-now-main-page']
    private final SelenideElement analyzeNowPage = $x("//div[contains(text(),'Analyze Now')]");

    public void login(String login, String password) {
        emailInput.sendKeys(login);
        passwordInput.sendKeys(password);
        loginButton.click();
        analyzeNowPage.shouldBe(visible, Duration.ofSeconds(10));
        if (closeIconNumberVerification.is(visible)) {
            closeIconNumberVerification.click();
        } else if (closeIconNumberVerification.is(disappear)) {
            closeIconNumberVerification.shouldBe(disappear);
        }
    }

    public void invalidLogin(String invalidLogin, String invalidPassword) {
        emailInput.sendKeys(invalidLogin);
        passwordInput.sendKeys(invalidPassword);
        loginButton.click();
    }

    public void checkLoginSuccessful() {
            analyzeNowPage.shouldBe(visible);
    }

    public void checkLoginUnsuccessful() {
        errorText.shouldBe(visible);
        errorText.shouldHave(text("Invalid username or password"));
    }

    public void loginDefaultUser(String defaultLogin, String defaultPassword) {
        emailInput.sendKeys(defaultLogin);
        passwordInput.sendKeys(defaultPassword);
        loginButton.click();
        sleep(3000);
        if (closeIconNumberVerification.is(visible)) {
            closeIconNumberVerification.click();
        }
    }

    public void loginAdminAccount(String login, String password) {
        emailInput.sendKeys(login);
        passwordInput.sendKeys(password);
        loginButton.click();
        if (closeIconNumberVerification.is(visible)) {
            closeIconNumberVerification.click();
        }
    }

    public void loginWithRolesSOAndLM(String rolesLogin, String rolesPass) {
        emailInput.sendKeys(rolesLogin);
        passwordInput.sendKeys(rolesPass);
        loginButton.click();
    }

    public void loginWithoutCountry(String login, String password) {
        logoutIcon.click();
        emailInput.sendKeys(login);
        passwordInput.sendKeys(password);
        loginButton.click();
        if (closeIconNumberVerification.is(visible)) {
            closeIconNumberVerification.click();
        } else {
            closeIconNumberVerification.click();
        }
    }

    public void checkForgotPasswordAndBackButtons() {
        mainBlockTitle.shouldHave(text("Hello! Welcome back."));
        forgotPasswordButton.click();
        mainBlockTitle.shouldHave(text("Forgot password?"));
        forgotPasswordText.shouldHave(text("Provide your account’s email for which you want to reset password"));
        backToLoginButton.click();
        mainBlockTitle.shouldHave(text("Hello! Welcome back."));
    }

    public void logout() {
        actions().moveToElement(logoutIcon).perform();
        logoutIcon.click();
    }

    public void sendingPasswordReset(String email) {
        forgotPasswordButton.click();
        mainBlockTitle.shouldHave(text("Forgot password?"));
        forgotPasswordText.shouldHave(text("Provide your account’s email for which you want to reset password"));
        emailInput.sendKeys(email);
        sendButton.click();
    }

    public void checkPasswordResetPopup() {
        notificationPopup.shouldBe(visible);
        notificationPopup.shouldHave(text("The email has successfully been sent."));
    }

    public void checkingLvaTeachFooterBlock() {
        lvaTeachResearchedByBlock.shouldBe(visible);
        lvaTeachResearchedByBlock.shouldHave(text("Layered Voice Analysis Technology "));
    }

    public void checkingBackToLoginButton() {
        havingTroubleButton.click();
        mainBlockTitle.shouldHave(text("Please fill in the details and we will get back to you as soon as possible."));
        backToLoginButton.click();
        mainBlockTitle.shouldHave(text("Hello! Welcome back."));
    }
}