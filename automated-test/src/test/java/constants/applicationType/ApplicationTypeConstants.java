package constants.applicationType;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;

public class ApplicationTypeConstants {

    public static class ApplicationTypes {
        public static final SelenideElement TEST_APPLICATION_TYPE = $x("//div[@class='d-flex link-btn'][text()='Test']");
        public static final SelenideElement TEST_NAME_APPLICATION_TYPE = $x("//div[@class='d-flex link-btn'][text()='Test name field']");
        public static final SelenideElement CALL_CENTER_APPLICATION_TYPE = $x("//div[@class='bt-td-container'][text()=' api']/../..//div[@class='d-flex link-btn'][text()='Call Center - Standard']");
    }

    public static class ApplicationTypeTitles {
        public static final String LVA_APP_TYPE_TITLE = "Application Type (LVA)";
        public static final String TEST_APP_TYPE_TITLE = "Application Type (Test)";
        public static final String TEST_NAME_APP_TYPE_TITLE = "Application Type (Test name field)";
        public static final String CALL_CENTER_APP_TYPE_TITLE = "Application Type (Call Center - Standard)";
    }

    public static class ApplicationTypeFieldsData {
        public static final String DEFAULT_NAME = "Test";
        public static final String TEST_NAME = "Test name field";
        public static final String PLUG_NAME = "CCC";
        public static final String DOCKER_SERVICE_NAME = "Docker";
        public static final String CLOUD_SERVICE_NAME = "Cloud";
        public static final String LICENSE_NUMBER = "LV021000166";
        public static final String TEST_STT_PRICE = "2";
        public final static String CLOUD_PRICE_PER_UNIT = "0.005";
        public final static String DOCKER_PRICE_PER_UNIT = "0.4";
        public final static String DIAMOND_EMOTIONS = "Emotionplayer_description";
        public final static String RISK_EMOTION_PLAYER = "Riskplaye_description";
        public static final String CALL_CENTER_NAME_DEFAULT = "Call Center - Standard";
        public static final String CALL_CENTER_PLUG_NAME = "CAL";
        public static final String CALL_CENTER_LICENSE_NUMBER = "LV021000166";
        public static final String CALL_CENTER_STT_PRICE = "0";
    }

    public static class ApplicationTypeDropDowns {
        public static final SelenideElement PERMISSION_LEVEL_DROPDOWN = $x("//div[text()='Permission Level ']/../..//div[@class='multiselect-wrapper']");
        public static final SelenideElement STATUS_DROPDOWN = $x("//div[text()='Status ']/../..//div[@class='multiselect-wrapper']");
        public static final SelenideElement GROUPS_DROPDOWN = $x("//div[text()='Groups ']/../..//div[@class='multiselect-wrapper']");
        public static final SelenideElement CLOUD_CHARGE_TYPE_DROPDOWN = $x("//div[text()='Cloud']/..//div[text()='Charge Type ']/../..//div[@class='multiselect-wrapper']");
        public static final SelenideElement CLOUD_CHARGE_UNIT_DROPDOWN = $x("//div[text()='Cloud']/..//div[text()='Charge Unit ']/../..//div[@class='multiselect-wrapper']");
        public static final SelenideElement CLOUD_CREDIT_TYPE_DROPDOWN = $x("//div[text()='Cloud']/..//div[text()='Credit Type ']/../..//div[@class='multiselect-wrapper']");
        public static final SelenideElement DOCKER_CHARGE_TYPE_DROPDOWN = $x("//div[text()='Docker']/..//div[text()='Charge Type ']/../..//div[@class='multiselect-wrapper']");
        public static final SelenideElement DOCKER_CHARGE_UNIT_DROPDOWN = $x("//div[text()='Docker']/..//div[text()='Charge Unit ']/../..//div[@class='multiselect-wrapper']");
        public static final SelenideElement DOCKER_CREDIT_TYPE_DROPDOWN = $x("//div[text()='Docker']/..//div[text()='Credit Type ']/../..//div[@class='multiselect-wrapper']");
    }

    public static class ApplicationTypePermissionLevels {
        public static final SelenideElement ZERO_PERMISSION_LEVEL = $x("//li[@id='multiselect-option-0']");
        public static final SelenideElement FIRST_PERMISSION_LEVEL = $x("//li[@id='multiselect-option-1']");
        public static final SelenideElement SECOND_PERMISSION_LEVEL = $x("//li[@id='multiselect-option-2']");
        public static final SelenideElement THIRD_PERMISSION_LEVEL = $x("//li[@id='multiselect-option-3']");
        public static final SelenideElement FOURTH_PERMISSION_LEVEL = $x("//li[@id='multiselect-option-4']");
        public static final SelenideElement FIFTH_PERMISSION_LEVEL = $x("//li[@id='multiselect-option-5']");
    }

    public static class ApplicationTypeStatuses {
        public static final SelenideElement PUBLISHED_STATUS = $x("//li[@id='multiselect-option-published']");
        public static final SelenideElement COMING_SOON_STATUS = $x("//li[@id='multiselect-option-comingsoon']");
        public static final SelenideElement PRIVATE_STATUS = $x("//li[@id='multiselect-option-private']");
    }

    public static class ApplicationTypeGroups {
        public static final SelenideElement CONTACT_CENTERS_GROUP = $x("//li[@id='multiselect-option-app_group_coc']");
        public static final SelenideElement RISK_ASSESSMENT_GROUP = $x("//li[@id='multiselect-option-app_group_ras']");
        public static final SelenideElement HR_SECURITY_VETTING_GROUP = $x("//li[@id='multiselect-option-app_group_sec']");
        public static final SelenideElement MACHINE_HUMAN_INTERFACE_GROUP = $x("//li[@id='multiselect-option-app_group_mac']");
        public static final SelenideElement PSYCHO_MEDICAL_EVALUATION_GROUP = $x("//li[@id='multiselect-option-app_group_psy']");
        public static final SelenideElement PROFESSION_INVESTIGATIONS_GROUP = $x("//li[@id='multiselect-option-app_group_inv']");
        public static final SelenideElement ENTERTAINMENT_MATCH_MAKING_GROUP = $x("//li[@id='multiselect-option-app_group_fun']");
        public static final SelenideElement ACADEMIC_RESEARCH_GROUP = $x("//li[@id='multiselect-option-app_group_acd']");
        public static final SelenideElement OTHER_GROUP = $x("//li[@id='multiselect-option-app_group_etc']");
    }

    public static class Deployments {
        public static final SelenideElement CHARGE_TYPE_DAYS = $x("//div[@class='multiselect-wrapper']/..//li[@id='multiselect-option-days']");
        public static final SelenideElement DOCKER_CHARGE_TYPE_DAYS = $x("//div[text()='Docker']/..//div[@class='multiselect-wrapper']/..//li[@id='multiselect-option-days']");
        public static final SelenideElement CHARGE_TYPE_CREDIT = $x("//div[@class='multiselect-wrapper']/..//li[@id='multiselect-option-credit']");
        public static final SelenideElement DOCKER_CHARGE_TYPE_CREDIT = $x("//div[text()='Docker']/..//div[@class='multiselect-wrapper']/..//li[@id='multiselect-option-credit']");
        public static final SelenideElement CHARGE_UNIT_TEST = $x("//div[@class='multiselect-wrapper']/..//li[@id='multiselect-option-test']");
        public static final SelenideElement DOCKER_CHARGE_UNIT_TEST = $x("//div[text()='Docker']/..//div[@class='multiselect-wrapper']/..//li[@id='multiselect-option-test']");
        public static final SelenideElement DOCKER_CHARGE_UNIT_MINUTE = $x("//div[text()='Docker']/..//div[@class='multiselect-wrapper']/..//li[@id='multiselect-option-minute']");
        public static final SelenideElement DOCKER_CHARGE_UNIT_DAY = $x("//div[text()='Docker']/..//div[@class='multiselect-wrapper']/..//li[@id='multiselect-option-day']");
        public static final SelenideElement CHARGE_UNIT_MINUTE_CUMULATIVE = $x("//div[@class='multiselect-wrapper']/..//li[@id='multiselect-option-minute']");
        public static final SelenideElement CHARGE_UNIT_MINUTE_ROUNDED = $x("//div[@class='multiselect-wrapper']/..//li[@id='multiselect-option-minute_rounded']");
        public static final SelenideElement CREDIT_TYPE_DAYS = $x("//div[@class='multiselect-wrapper']/..//li[@id='multiselect-option-dy']");
        public static final SelenideElement DOCKER_CREDIT_TYPE_DAYS = $x("//div[text()='Docker']/..//div[@class='multiselect-wrapper']/..//li[@id='multiselect-option-dy']");
        public static final SelenideElement DOCKER_CREDIT_TYPE_DOLLARS = $x("//div[text()='Docker']/..//div[@class='multiselect-wrapper']/..//li[@id='multiselect-option-do']");
        public static final SelenideElement CREDIT_TYPE_DOLLARS = $x("//div[@class='multiselect-wrapper']/..//li[@id='multiselect-option-do']");
    }
}