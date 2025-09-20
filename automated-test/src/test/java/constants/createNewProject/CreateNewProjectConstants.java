package constants.createNewProject;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;

public class CreateNewProjectConstants {
    public static class ApplicationGroups {
        public static final SelenideElement RISK_ASSESSMENT_APP_GROUP = $x("//div[@class='app-type-wrapper']//div[text()='Risk Assessment']");
        public static final SelenideElement CALL_CENTERS_APP_GROUP = $x("//div[@class='app-type-wrapper']//div[text()='Call Centers']");
    }

    public static class Applications {
        public static final SelenideElement TEST_CALL_CENTER_STANDARD_APP = $x("//div[@class='app-type-item']//div[text()='Test name field']");
        public static final SelenideElement CALL_CENTER_STANDARD_APP = $x("//div[@class='app-type-item']//div[text()='Call Center - Standard']");
    }
}
