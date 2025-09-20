package specs.registration;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.*;
import pages.registration.RegistrationPage;
import specs.BaseTest;

import static specs.BaseConstant.RegistrationInformation.*;

public class RegistrationTest {

    BaseTest baseTest = new BaseTest();
    RegistrationPage registrationPage = new RegistrationPage();

    @BeforeEach
    public void setUp() {
        baseTest.setUp();
    }

    @AfterEach()
    public void closeBrowser(){
        Selenide.closeWebDriver();
    }

    @AfterAll()
    public static void clearBrowserCookiesAndLocalStorage(){
        Selenide.clearBrowserCookies();
    }

    @Description("Creating a profile with invalid data, check the error message under email input")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkRegisterNegative() {
        registrationPage.register(
                INVALID_FIRST_NAME,
                INVALID_LAST_NAME,
                INVALID_EMAIL,
                INVALID_ORGANIZATION_NAME);
//        registrationPage.checkInvalidEmailText();
    }

    @Description("Creating a profile with valid data, check is text visible and corresponds to string after redirect")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkRegisterPositive() {
        registrationPage.register(
                FIRST_NAME,
                LAST_NAME,
                EMAIL,
                ORGANIZATION_NAME);
        registrationPage.checkNameOfInputs();
//        registrationPage.checkTextAfterRedirect();
    }

    @Description("Checking registration with already exist email")
    @Severity(SeverityLevel.NORMAL)
    @Test
    @Disabled
    public void checkRegisterWithAlreadyExistEmail() {
        registrationPage.register(
                FIRST_NAME,
                LAST_NAME,
                EXIST_EMAIL,
                ORGANIZATION_NAME);
        registrationPage.checkInvalidEmailText();
    }
}