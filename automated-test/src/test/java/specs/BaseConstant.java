package specs;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;

public class BaseConstant {

    public static class Urls {
        public final static String DEV_ORG_URL = "https://dev-org.nemesysco-api.com/login";
        public final static String DEV_ADMIN_URL = "https://dev-admin.nemesysco-api.com/login";
        public final static String PROD_URL = "https://emlo.cloud/login";
        public final static String DOCKER_URL = "http://localhost:8080/";
    }

    public static class LoginInformation {
        public final static String LOGIN = "artyom.m@tahion.pro";
        public final static String PASSWORD = "Password";
        public final static String PASSWORD2 = "Pk$32111";
        public final static String INCORRECT_LOGIN = "QWEar1tyom.m+1@tahion.pro";
        public final static String EXIST_LOGIN_WITH_DIFFERENT_CASE = "dAniEl+102@tahion.pro";
        public final static String INCORRECT_PASSWORD = "123123123QWE";
        public final static String DEFAULT_USER_LOGIN = "artyom.m+1@tahion.pro";
        public final static String LOW_BALANCE_LOGIN = "daniel+777@tahion.pro";
        public final static String DEFAULT_USER_PASS = "123123123";
        public final static String PRODUCTION_ADMIN_LOG = "artyom.m+1@tahion.pro";
        public final static String PRODUCTION_ADMIN_PASS = "123123123q";
        public final static String PRODUCTION_DEFAULT_USER_LOG = "";
        public final static String PRODUCTION_DEFAULT_USER_PASS = "";
        public final static String ROLES_LOGIN = "artyom.m+228@tahion.pro";
        public final static String ROLES_PASS = "KSYLLW3Z";
        public final static String LOGIN_USER_98 = "artyom.m+98@tahion.pro";
        public final static String PASSWORD_USER_98 = "T6XWAMNT";
        public final static String LOGIN_WITHOUT_ORG_INFO = "artyom.m+229@tahion.pro";
        public final static String PASS_WITHOUT_ORG_INFO = "5HCE3C8D";
        public final static String LOGIN_USER_WITHOUT_BILLING = "artyom.m+488@tahion.pro";
        public final static String PASS_USER_WITHOUT_BILLING = "KAJ165MZ";
        public final static String CLEAR_ACC_LOGIN = "artyom.m+493@tahion.pro";
        public final static String LOGIN_WITHOUT_JSON_MODIFY_PERMISSION = "artyom.m+01@tahion.pro";
        public final static String LOGIN_WITHOUT_JSON_READ_PERMISSION = "artyom.m+228@tahion.pro";
        public final static String PASSWORD_WITHOUT_JSON_READ_PERMISSION = "KSYLLW3Z";
        public final static String LOW_LEVEL_PERMISSION_LOGIN = "artyom.m+494@tahion.pro";
        public final static String PLATINUM_ACCOUNT_LOGIN = "artyom.m+996@tahion.pro";
        public final static String EMPTY_ACCOUNT = "artyom.m+992@tahion.pro";
        public final static String USER_WITHOUT_PREMIUM_SERVICES = "daniel+15@tahion.pro";
        public final static String USER_WITHOUT_PREMIUM_SERVICES_2 = "daniel+90@tahion.pro";
        public final static String ORG_APPTONE_ADMIN = "daniel+16@tahion.pro";
        public final static String EMPTY_APPTONE_USER = "daniel+90@tahion.pro";
        public final static String DEFAULT_APPTONE_USER = "daniel@tahion.pro";
        public final static String DEFAULT_DR_USER = "daniel+qa12@tahion.pro";
        public final static String USER_WITH_CAMPAIGN_READ_PERMISSION = "daniel+200@tahion.pro";
        public final static String USER_WITHOUT_CAMPAIGN_READ_EDIT_PERMISSION = "daniel+660@tahion.pro";
    }

    public static class CouponTypesInformation {
        public final static String COUPON_NAME = "Coupon test name unique";
        public final static String PROMOTION_TEXT = "Promotion test text unique";
        public final static String MAX_USAGE_PER_AFFILIATE = "1";
        public final static String MAX_USAGE_TOTAL = "1";
        public final static String MIN_PURCHASE_AMOUNT = "1";
        public final static String PAYMENT_TO_AFFILIATE = "1";
    }

    public static class LicenseKeysInformation {
        public final static String SERVICE_NAME = "Test service name unique";
        public final static String SYSTEM_ID = "112233";
        public final static String LOCKER_CODE = "VA7-220223";
        public final static String CREDITS = "2";
        public final static String LICENSE_NUMBER = "VA7-220223";
        public final static String PLUG_NAME = "Test plug name unique";
        public final static String SEATS = "2";
        public final static String ORGANIZATION_NAME = "Test organization name unique";
        public final static String REASON_FOR_CREATING = "Reason for creating unique";
        public final static String INCORRECTLY_ORGANIZATION_NAME = "namenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamen";
        public final static String INCORRECTLY_REASON_FOR_CREATING = "namenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamen" +
                "namenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamen" +
                "namenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamen" +
                "namenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamen" +
                "namenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamenamen";

    }

    public static class DockerInformation {
        public final static String API_KEY = "2b767581-1f1d-484f-a1b3-5f79d2183b71";
        public final static String API_KEY_PASSWORD = "LF$JZVEJ1LB9SAYG8$^D%91UK8V)P(JZMYJCC#T8D1B1GZVB5NVLKYU@PWJQBTNC";
        public final static String DOCKER_NAME = "160323 Test application eee";
        public final static String DOCKER_LICENSE = "";
    }

    public static class CustomerSupportInformation {
        public final static String TICKET_SUBJECT = "Test tickets subject unique";
        public final static String TICKET_MESSAGE = "Test tickets message unique";
    }

    public static class RegistrationInformation {
        public final static String FIRST_NAME = "Test";
        public final static String LAST_NAME = "User";
        public final static String EMAIL = "artyom.m+14@tahion.pro";
        public final static String EXIST_EMAIL = "dAnIel+102@tahion.pro";
        public final static String PHONE_NUMBER = "29 123 45 67";
        public final static String COUNTRY = "Belarus";
        public final static String ORGANIZATION_NAME = "Test Organization QWE";
        public final static String INVALID_FIRST_NAME = "~!@#123";
        public final static String INVALID_LAST_NAME = "~~!@#%#123";
        public final static String INVALID_EMAIL = "~!@#$#@%@";
        public final static String INVALID_PHONE_NUMBER = "291234567";
        public final static String INVALID_COUNTRY = "QWERTY";
        public final static String INVALID_ORGANIZATION_NAME = "~@!!$@%%#";
        public final static String NON_EXIST_EMAIL = "viktor.s+100@tahion.pro";
        public final static String VIKTOR_EXIST_EMAIL = "viktor.s@tahion.pro";
    }

    public static class ProjectInformation {
        public final static String APPROVE_ACTION = "I understand";
        public final static String COMMENT = "Test comment to project";
        public final static String PROJECT_TITLE = "Test 001";
        public final static String APPLICATION_TITLE = "Test 002";
        public final static String MY_IP = "188.124.205.192";
        public final static String MY_IP_NAME = "Test 001 My IP Name";
        public final static String TESTS_PER_DAY_VALID_VALUE = "10";
        public final static String TESTS_PER_DAY_SECOND_VALID_VALUE = "11";
        public final static String TESTS_PER_DAY_INVALID_VALUE = "9";
        public final static String TEST_PROJECT_NAME = "qwe 1";
        public final static String SECOND_TEST_PROJECT_NAME = "qwe 2";
    }

    public static class ChangeOrganizationInfo {
        public final static String COMPANY_NAME = "New unique organization test name";
        public final static String VAT_TAX_ID = "555444";
        public final static String NOTIFICATIONS_EMAIL = "artyom.m@tahion.pro";
        public final static String INVOICES_EMAIL = "artyom.m@tahion.pro";
        public final static String PROVINCE = "New unique organization test province";
        public final static String CITY = "New unique organization test city";
        public final static String STREET_ADDRESS = "New unique organization street address 123";
        public final static String ZIP_CODE = "123456";
        public final static String BILLING_EMAIL = "artyom.m+01@tahion.pro";
        public final static String INVALID_NOTIFICATIONS_EMAIL = "artyom.m@t";
        public final static String INVALID_INVOICES_EMAIL = "artyom.m@ta";
    }

    public static class ChangePersonalInfo {
        public final static String CURRENT_PASSWORD = "123123123";
        public final static String NEW_PASSWORD = "123123123";
        public final static String REPEAT_PASSWORD = "123123123";
        public final static String JOB_TITLE = "New job title test";
        public final static String PERSONAL_PHONE_NUMBER = "467654321";
        public final static String OFFICE_NUMBER = "123";
        public final static String EXT_NUMBER = "321";
        public final static String WEBPAGE = "www.newtestpagekek.com";
    }

    public static class PaymentInformation {
        public final static String PAYMENT_FIRST_NAME = "Test";
        public final static String PAYMENT_LAST_NAME = "User";
        public final static String PERSONAL_ID = "";
        public final static String EMAIL_PAYMENT = "";
        public final static String CARD_NUMBER = "2222420000001113";
        public final static String CARD_DATE = "0826";
        public final static String CARD_CVV = "228";
        public final static String CARD_OWNER_NAME = "testCardOwner";
        public final static String CARD_NAME = "";
        public final static String PAYMENT_AMOUNT = "10";
        public final static String BACKUP_PAYMENT_FIRST_NAME = "User";
        public final static String BACKUP_PAYMENT_LAST_NAME = "Test";
        public final static String BACKUP_CARD_NUMBER = "2223000048410010";
        public final static String BACKUP_CARD_DATE = "0926";
        public final static String BACKUP_CARD_CVV = "822";
        public final static String INVALID_CARD_OWNER_ID = "52";
        public final static String INVALID_CARD_NUMBER = "2352355325322353";
        public final static String INVALID_CARD_DATE = "1241";
        public final static String INVALID_CARD_CVV = "1";
        public final static String INVALID_BALANCE_IS_BELOW = "19";
        public final static String INVALID_TOPUP_MY_CREDITS = "49";
        public final static String BALANCE_IS_BELOW = "20";
        public final static String TOPUP_MY_CREDITS = "70";
        public final static String AMERICAN_EXPRESS_NUMBER = "374245455400126";
        public final static String AMERICAN_EXPRESS_DATE = "0526";
        public final static String AMERICAN_EXPRESS_CVV = "1234";
        public final static String UNION_PAY_NUMBER = "6250941006528599";
        public final static String UNION_PAY_DATE = "0626";
        public final static String UNION_PAY_CVV = "123";
        public final static String DISCOVER_NUMBER = "6011000180331112";
        public final static String DISCOVER_DATE = "0226";
        public final static String DISCOVER_CVV = "321";
        public final static String JCB_NUMBER = "3566000020000410";
        public final static String JCB_DATE = "0226";
        public final static String JCB_CVV = "123";
        public final static String WRONG_EXP_DATE_CARD_NUMBER = "5425233430109903";
        public final static String WRONG_EXP_DATE_CARD_DATE = "1226";
        public final static String CARDCOM_CARD_NUMBER = "4580000000000000";
        public final static String CARDCOM_SECURITY_NUMBER = "123";
        public final static String CARDCOM_OWNERS_ID = "040617649";
        public final static String CARDCOM_OWNER_NAME = "Card Owner";
        public final static String CARDCOM_EMAIL_ADDITIONAL = "test@mail.com";
        public final static String CARDCOM_NAME_ADDITIONAL = "Test User Name";
    }

    public static class Documentation {
        public final static String HASHTAG_IMAGE = "TEST";
        public final static String SECOND_HASHTAG_IMAGE = "image";
        public final static String MENU_TITLE = "Test title name";
        public final static String NAME = "Test name";
        public final static String CODE = "4422";
        public final static String SEARCH_TAGS = "Test tag";
        public final static String TEXT_AREA_TEXT = "Test area text";
        public final static String SEARCH_TEXT = "Dn";
        public final static String CALL_CENTER_TEXT = "Call Center - Standard Price";
    }

    public static class AdminToolsApplicationType {
        public final static String STT_PRICE = "0";
        public final static String CHAT_GPT_PRICE = "0";
        public final static String LVA_STT_PRICE = "1";
        public final static String LVA_CHAT_GPT_PRICE = "1";
        public final static String DESCRIPTION = "Test description text";
        public final static String CLEAN_VOICE_PRICE = "228";
        public final static String DEFAULT_CLEAN_VOICE_PRICE = "1";
    }

    public static class SystemText {
        public final static String TEST_BASIC_TEXT = "Test";
        public final static String DEFAULT_BASIC_TEXT = "Basic Test";
    }

    public static class Roles {
        public final static String SYSTEM_ADMIN_ROLE = "System Admin";
    }

    public static class GiftsAndDiscounts {
        public final static String SUM = "1";
        public final static String FIVE_DOLLARS = "5";
        public final static String DISCOUNT_PERCENT = "40";
        public final static String GIFTS_AND_DISCOUNT_COMMENT = "test";
    }

    public static class DurationForWait {
        public final static int EXPLICIT_WAIT = 60;
        public final static int IMPLICIT_WAIT = 15;
    }

    public static class SystemSettingsJson {
        public final static String VALID_JSON = "{\n" +
                "  \"data\": \"qwe\"";
        public final static String INVALID_JSON = "{\n" +
                "  \"data\": \"qwe\"" +
                ",";
        public final static String NEW_JSON = "{\n" +
                "  \"data\": \"qwe\",\n" +
                "  \"qqq\": \"ewq\"\n";
    }

    public static class EmotionalDiamond {
        public final static String BACKGROUND_NOISE = "10";
        public final static String NOTIFY_WRONG_EMOTIONAL_DIAMOND_MESSAGE = "ERROR: -10200, Ffmpeg conversion failed";
    }

    public static class DiscoveryReport {
        public final static String NOTIFY_WRONG_DISCOVERY_REPORT_MESSAGE = "ERROR: -10200, Ffmpeg conversion failed";
    }

    public static class FeelGptAi {
        public final static String ACTIVITY_NAME = "Automated test";
        public final static String CATEGORY_NAME = "Auto test";
        public final static String MODIFY_INSTRUCTIONS = "What is H2O?";
        public final static String MODIFY_INSTRUCTIONS_EDIT = "What is SO4?";
        public final static String TEMPERATURE = "1";
        public final static String LONG_DESCRIPTION_FRAME_TEXT = "Long text advisor created by autotest area test text";
        public final static String SHORT_DESCRIPTION_FRAME_TEXT = "Advisor created by autotest Short Description test text";
        public final static String GUIDELINES_FRAME_TEXT = "Please evaluate the risks and opportunities Guidelines test text";
        public final static String ANALYSIS_CONTEXT_FRAME_TEXT = "Please evaluate the risks and opportunities Analysis Context test text";
        public final static String GENERAL_SETTINGS_TEXT = "Please evaluate the risks and opportunities General Settings test text";
        public final static String REPORT_INSTRUCTIONS_TEXT = "Provide a detailed report and your analytics Report Instructions test text";
        public final static String LOG_SUMMARY_INSTRUCTIONS = "Provide a detailed report and your analytics Log Summary instructions test text";
        public final static String UPLOAD_ERROR = "File type error";
        public final static String ERROR_FOR_NOT_SUPPORTED_FORMAT_BY_BROWSER = "File format not supported. Please choose a different file to upload";
    }

    public static class PaymentsReport {
        public final static String ORG_NAME = "yariv";
    }

    public static class AppToneErrors {
        public final static String NOTIFY_TOO_LOW_BALANCE = "Insufficient credits. Please purchase more.";
    }

    public static class SelenideElements {
        public final static SelenideElement ADD_SERVISCE_BUTTON = $x("//div[@class='add-icon']//*[name()='svg']");
        public final static SelenideElement MODAL_IMPORTANT_NOTICE = $x("//div[@class='modal-content form']//div[text()='Important Notice']");
        public final static SelenideElement PIN_BUTTON = $x(" //*[@id='page_data']/div[1]/div[2]/div[2]/div[1]/div[1]/div[1]/div/div[2]/svg");
        public final static SelenideElement ICON_ON_ANALYZE_PAGE= $x("//div[contains(text(),'About Emotion Logic')]");
        public final static SelenideElement BACK_BUTTON_LOADER_PAGE_FEEL_GPT= $x("//div[@class='base-btn base-btn-outline w-auto']");
        public final static SelenideElement BACK_BUTTON_LOADER_PAGE_ED= $x("//div[@class='base-btn base-btn-outline base-btn-middle-size']");
        public final static SelenideElement BACK_BUTTON_LOADER_PAGE_DISCOVERY= $x("//div[@class='base-btn base-btn-outline']");
        public final static SelenideElement BACK_TO_RESULTS_BUTTON_DISCOVERY_ED= $x("//div[@class='base-btn w-50 base-btn-outline']");
        public final static SelenideElement BACK_TO_RESULTS_BUTTON_FEEL_GPT= $x("//div[@class='base-btn base-btn-outline']");
        public final static SelenideElement COMPLETED_STATUS = $x("//*[@id='multiselect-option-completed']");
        public final static SelenideElement FAILED_STATUS = $x("//*[@id='multiselect-option-failed']");
        public final static SelenideElement CANCELED_STATUS = $x("//*[@id='multiselect-option-canceled']");
        public final static SelenideElement PUBLICK_ACTIVITY_APPTONE = $x("//div[@data-test-id='7b6b09b6-517a-4ca6-963e-3a50846e62fc']");
        public final static SelenideElement PUBLICK_COPY_ACTIVITY_APPTONE = $x("//div[@data-test-id='b6d98ee6-7de8-4319-b01f-8077bce88f39']//div[@class='an__footer__hidden']");
        public final static SelenideElement ATEST_ACTIVITY_APPTONE = $x("//div[@data-test-id='d555b7e1-0357-4e25-97e5-cbdfc029a026']");
        public final static SelenideElement COPIE_PUBLICK_ACTIVITY_APPTONE = $x("//div[@data-test-id='7b6b09b6-517a-4ca6-963e-3a50846e62fc']//div[@class='an__footer__hidden']");
        public final static SelenideElement ATEST_ACTIVITY_APPTONE_FOOTER = $x("//div[@class='an__header__title_inner' and text()='Atest']");
        public final static SelenideElement ATEST_EDIT_ID = $x("//a[@id='apptone_questionnaires_edit_atest']");
        public final static SelenideElement PUBLICK_ACTIVITY_NAME_APPTONE = $x("//div[@class='an__header__title_inner' and text()='Publick - Copy']");
        public final static SelenideElement PUBLICK_COPY_EDIT_ID = $x("//a[@id='apptone_questionnaires_edit_publick___copy']");
        public final static SelenideElement ARCHIVE_QUESTIONNAIRE_EDIT_ICON = $x("//a[@id='apptone_questionnaires_edit_archive']");
        public final static SelenideElement ARCHIVE_ACTIVITY_APPTONE = $x("//div[@data-test-id='78a5107d-4d95-4a82-a32b-80d9843fc30f']");
        public final static SelenideElement INVALID_FORMAT_ERROR = $x("//div[@class='base-image-select-container']");
        public final static SelenideElement ARCHIVE_QUESTIONNAIRE_ID = $x("//div[@data-test-id='78a5107d-4d95-4a82-a32b-80d9843fc30f']//div[@class='an__footer__hidden']");
        public final static SelenideElement NOT_SUPPORTED_FILE = $x("//div[contains(text(),'File format not supported. Please choose a different file to upload')]");
        public final static SelenideElement UPLOAD_ERROR_FEEL_GPT = $x("//div[@class='base-input-error']");
        public final static SelenideElement UPLOAD_ERROR_ED = $x("//div[@class='upload-area-part base-input-error']");
        public final static SelenideElement TEST_ACTIVITY_ED = $x("//div[@data-test-id='98f849c2-5564-4fe0-be36-77b14bf3e58a']//div[@class='an__body align-items-end mb-end w-100']/div[@class='d-flex flex-column w-100 gap-3']/div[2]//*[name()='svg']//*[name()='path' and contains(@d,'M29.204 22')]");
        public final static SelenideElement MIN_FILE_LENGTH_FIELD_FEEL_GPT = $x("//div[9]//div[1]//label[1]//input[1]");
        public final static SelenideElement MAX_FILE_LENGTH_FIELD_FEEL_GPT = $x("//div[10]//div[1]//label[1]//input[1]");
        public final static SelenideElement MIN_FILE_LENGTH_FIELD_ED = $x("//*[@id=\"page_data\"]/div[1]/div[2]/div/div[3]/div[1]/div[2]/div[1]/div[10]/div/label/input");
        public final static SelenideElement MAX_FILE_LENGTH_FIELD_ED = $x("//*[@id=\"page_data\"]/div[1]/div[2]/div/div[3]/div[1]/div[2]/div[1]/div[11]/div/label/input");
        public final static SelenideElement CREATE_BUTTON_FOR_FEEL_GPT = $x("//div[@class='base-btn w-auto']");
        public final static SelenideElement GENERAL_TAB = $x("//div[contains(text(),'General')]");
        public final static SelenideElement SETTINGS_TAB = $x("//div[contains(text(),'Settings')]");
        public final static SelenideElement AI_Instructions_TAB = $x("//div[contains(text(),' AI Instructions')]");
        public final static SelenideElement PUBLIC_CHECKBOX = $x("//span[text()='Public']/..//span[@class='base-checkbox-checkmark base-checkbox-checkmark-mr']");
        public final static SelenideElement PREMIUM_SERVICE_CHECKBOX = $x("//span[text()='Premium Service']/..//span[@class='base-checkbox-checkmark base-checkbox-checkmark-mr']");
        public final static SelenideElement CARD_GLOW_CHECKBOX = $x("//span[text()='Card Glow']/..//span[@class='base-checkbox-checkmark base-checkbox-checkmark-mr']");
        public final static SelenideElement NEW_SERVICE_CHECKBOX = $x("//span[text()='New']/..//span[@class='base-checkbox-checkmark base-checkbox-checkmark-mr']");
        public final static SelenideElement CANCEL_BUTTON = $x("//div[text()='Cancel']");
        public final static SelenideElement CREATE_BUTTON = $x("//div[text()='Create']");
    }

    public static class PageTitles {
        public final static String APP_TONE_PAGE_TITLE = "AppTone";
        public static final String ACCOUNTS_DISTRIBUTOR_PAGE_TITLE = "Account Information (distributor 5% discount test)";
        public static final String DISTRIBUTOR_PAGE_TITLE = "Admin Tools - Distributors";
    }

    public static class AppToneData {
        public final static String TOPIC_TITLE = "New Test";
        public final static String QUESTION_TEXT = "New Test Question Text";
        public final static String EDIT_QUESTION_NAME = "ATest Questionnaire Name";
        public final static String EDIT_QUESTION_DESCRIPTION = "Test Questionnaire Description";
        public final static String EDIT_QUESTION_CLOSING_AREA = "Test Thank You";
        public final static String EDIT_QUESTION_RETRY_MESSAGE = "Test Retry Message";
        public final static String EDIT_QUESTION_GPT_MESSAGE = "Test GPT Message";
        public final static String EDIT_QUESTION_TEMPERATURE = "0.1";
        public final static String EDIT_QUESTION_IMAGE = "IMAGE";
        public final static String RETURN_QUESTION_IMAGE = "Test2";
        public final static String RETURN_QUESTION_TEMPERATURE = "1";
        public final static String RETURN_QUESTION_GPT = "Test";
        public final static String RETURN_QUESTION_CLOSING_MESSAGE = "Closed";
        public final static String RETURN_QUESTION_RETRY_MESSAGE = "Retry";
        public final static String RETURN_QUESTION_NAME = "Atest";
        public final static String RETURN_QUESTION_DESCRIPTION = "SSS";
        public final static String SEND_TO_CUSTOMER_PHONE = "123";
        public final static String DANIEL_PHONE_NUMBER = "+375291944991";
        public final static String SPEC_SYMBOLS = "!@#$%^&*()_+!~-=/.,\":\",./][}{";
        public final static String QUESTIONARIE_MAIN_TEST = "Main_?Test";
        public final static String QUESTIONARIE_ATEST = "Atest";
        public final static String COMPLETED_STATUS_TEXT = "completed";
        public final static String FAILED_STATUS_TEXT = "failed";
        public final static String CANCELED_STATUS_TEXT = "CANCELLED";
        public final static String MIN_VALUE = "1";
        public final static String MAX_VALUE = "2";
        public final static String DEFAULT_MAX_VALUE = "60";
        public final static String DEFAULT_MIN_VALUE = "0.1";
        public final static String UPLOAD_FILE_LENGTH_ERROR = "Please upload an audio file that is between 1 minute and 2 minutes long";
        public final static String CAMPAIGN_NAME = "Dante_DMC";
        public final static String NEW_STATUS_CAMPAIGN = "New";
        public final static String ONGOING_STATUS_CAMPAIGN = "Ongoing";
        public final static String PAUSED_STATUS_CAMPAIGN = "Paused";

        public final static String ZELI = "Zeli";
    }

    public static class Accounts {
        public final static String TEST_COMPANY = "Qwe company";
        public final static String NEW_UNIQUE_COMPANY = "New unique organization test name";
        public final static String CREDITS_TEST_COMPANY = "credits test";
        public final static String TEST_POPUP_COMPANY = "test popup";
        public final static String ACCOUNT_ID = "KKLN-UG59"; //daniel+16@tahion.pro
    }

    public static class AnalyzeNowHomePage {
        public final static String SERVICE_NAME = "Test Name";
        public final static String SERVICE_DESCRIPTION = "Test Description";
        public final static String SERVICE_BULLET_TITLE = "Test Bullet Title";
        public final static String SERVICE_BULLET_TEXT = "Test Bullet Text";
        public final static String EDIT_SERVICE_DESCRIPTION = "Edit Test Description";
    }

    public static class FilesForAnalysis {
        public final static String THIRTY_MINUTES_VIDEO = "src/main/resources/Johann Wolfgang Von Goethe, Faust, Part 1.mp4";
        public final static String JOKER_FOR_AUTO_TEST = "src/main/resources/JokerForAutoTest.mp3";
        public final static String MONO_AUDIO = "src/main/resources/mono.wav";
        public final static String THREE_HOURS_AUDIO = "src/main/resources/threeHoursInterview.mp3";
        public final static String JAPAN_AUDIO = "src/main/resources/japan.wav";
        public final static String TEST_IMAGE = "src/main/resources/testImage.jpg";
        public final static String NOT_SUPPORTED_BY_BROWSER = "src/main/resources/notSupported.amr";
        public final static String CLINTON_MP4 = "src/main/resources/Clinton_denial.mp4";
        public final static String CLINTON_SEVEN_SEC_MP3 = "src/main/resources/clintonSevenSec.mp3";
        public final static String ESENIN_VIDEO = "src/main/resources/Esenin - pismo zhenshine.mp4";
        public final static String ESENIN_AUDIO = "src/main/resources/Esenin_Audio.mp3";
        public final static String MONO_M4A = "src/main/resources/test1 m4a test.m4a";
    }

    public static class NotificationPopupText {
        public final static String DATA_UPDATED_SUCCESSFULLY = "The data was successfully updated!";
        public final static String INVALID_PARAMETER = "api_keys.invalid_parameter";
    }

    public static class ApplicationTypesQwe {
        public final static SelenideElement CALL_CENTER_STANDARD = $x("//li[@id='multiselect-option-db9a2ca3-5d6e-4c98-9a8e-4f2cc0693dcc']");
        public final static SelenideElement CALL_CENTER_TELESALES = $x("//li[@id='multiselect-option-6b67543c-f9ca-455a-87ae-2cf47497b5ed']");
        public final static SelenideElement CALL_CENTER_RISK_ASSESSMENT = $x("//li[@id='multiselect-option-cff6bd22-f2f7-451d-a7b4-57fc5fab0056']");
    }

    public static class BasicElements {
        public static final SelenideElement ACCOUNT_LINK_BUTTON = $x("//div[@class='link-btn bt-td-container']");
        public static final SelenideElement SAVE_BUTTON = $x("//div[@class='base-btn'][text()='Save']");
    }
}