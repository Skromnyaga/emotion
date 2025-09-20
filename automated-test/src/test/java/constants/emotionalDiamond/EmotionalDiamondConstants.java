package constants.emotionalDiamond;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;//div[@class='breadcrumbs__title']

public class EmotionalDiamondConstants {
    public static class EmotionalDiamondEditPageElements {
        public static final SelenideElement PLUGIN_DROP_DOWN = $x("//*[@id='page_data']/div[1]/div[2]/div/div[2]/div[2]/div/div[2]/div/div[1]");
        public static final SelenideElement TEST_PLUGIN = $x("//li[@id='multiselect-option-5c0fe733-ba48-4b6b-b706-70741266be45']//div[text()='Test']");
        public static final SelenideElement TEST_NAME_PLUGIN = $x("//li[@id='multiselect-option-5c0fe733-ba48-4b6b-b706-70741266be45']//div[text()='Test name field']");
    }

    public static class EmotionalDiamondAdvisors {
        public static final SelenideElement ADVANCED_INSIGHT_LETS_GO_BUTTON = $x("//div[text()='Advanced Insights']/../../../../..//div[@class='an__body__button']");
        public static final SelenideElement ADVANCED_INSIGHT_EDIT_BUTTON = $x("//div[@data-test-id='c7b22a4d-d8f9-48f1-bbed-42795b0bca29']//*[name()='svg']");
    }
}
