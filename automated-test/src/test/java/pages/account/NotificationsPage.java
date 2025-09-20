package pages.account;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.refresh;

public class NotificationsPage {

    private final SelenideElement closeIconNumberVerification = $x("//div[@class='modal-close']");
    private final SelenideElement accountTools = $x("//div[@class='sidebar__group__header--title'][text()='Account']");
    private final SelenideElement notificationsModule = $x("//a[@href='/settings/notifications']//span[@class='sidebar_item-text'][normalize-space()='Notifications']");
    private final SelenideElement pageTitle = $x("//div[@class='breadcrumbs__title']");
    private final SelenideElement accountNotificationsSwitchButton = $x("(//span[@class='toggle-label'])[1]");
    private final SelenideElement billingNotificationsSwitchButton = $x("(//span[@class='toggle-label'])[2]");
    private final SelenideElement projectNotificationsSwitchButton = $x("(//span[@class='toggle-label'])[3]");
    private final SelenideElement userNotificationsSwitchButton = $x("(//span[@class='toggle-label'])[4]");
    private final SelenideElement newsAndMarketingEmailsSwitchButton = $x("(//span[@class='toggle-label'])[5]");
    private final SelenideElement howOftenSendNotificationsDropDown = $x("//div[@class='multiselect']");
    private final SelenideElement onceADayFromDropDown = $x("//li[@id='multiselect-option-1']");
    private final SelenideElement onceAWeekFromDropDown = $x("//li[@id='multiselect-option-2']");
    private final SelenideElement onceAMonthFromDropDown = $x("//li[@id='multiselect-option-3']");

    public void checkSwitchButtons() {
        accountNotificationsSwitchButton.click();
        billingNotificationsSwitchButton.click();
        projectNotificationsSwitchButton.click();
        userNotificationsSwitchButton.click();
        newsAndMarketingEmailsSwitchButton.click();
    }

    public void setDefaultSwitchButtons() {
        accountNotificationsSwitchButton.click();
        billingNotificationsSwitchButton.click();
        projectNotificationsSwitchButton.click();
        userNotificationsSwitchButton.click();
        newsAndMarketingEmailsSwitchButton.click();
    }

    public void checkDropDownContent() {
        howOftenSendNotificationsDropDown.click();
        onceAMonthFromDropDown.click();
        howOftenSendNotificationsDropDown.click();
        onceAWeekFromDropDown.click();
        howOftenSendNotificationsDropDown.click();
        onceADayFromDropDown.click();
        refresh();
        if (howOftenSendNotificationsDropDown.is(text("Once a month"))) {
            howOftenSendNotificationsDropDown.click();
            onceADayFromDropDown.click();
            howOftenSendNotificationsDropDown
                    .shouldBe(visible)
                    .shouldHave(text("Once a day"));
        }
    }
}
