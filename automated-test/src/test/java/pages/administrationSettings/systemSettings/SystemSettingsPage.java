package pages.administrationSettings.systemSettings;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.Keys;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static utils.CustomFramework.clickAndClear;

public class SystemSettingsPage {

    private final SelenideElement adminTools = $x("//div[contains(text(),'Admin Tools')]");
    private final SelenideElement sidebarSettings = $x("//span[normalize-space()='Settings']");
    private final SelenideElement systemSettings = $x("//a[@href='/admin/settings/settings']");
    private final SelenideElement saveButton = $x("//div[@class='base-btn mt-4']");
    private final SelenideElement notificationPopup = $x("//div[@class='badge-notify-text']");

    public void checkSystemSettingsIsDisappear() {
        adminTools.click();
        sidebarSettings.click();
        systemSettings.shouldBe(disappear);
    }


    public void clickingSaveButton() {
        saveButton.shouldBe(visible).scrollTo();
        saveButton.click();
    }

    public void checkThatSaveButtonIsNotVisible() {
        saveButton.shouldNotBe(visible);
    }

    public void checkPositiveNotificationPopup() {
        notificationPopup.shouldBe(visible);
        notificationPopup.shouldHave(text("Settings Updated"));
    }
}
