package constants.accounts;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;

public class AccountsConstants {

    public static class AccountsElements {
        public static final SelenideElement ASSIGN_DISTRIBUTOR_BUTTON = $x("//div[text()='Assign Distributor']");
        public static final SelenideElement DISTRIBUTOR_CONTAINER_EDIT_BUTTON = $x("//div[@class='distributor-link edit']");
        public static final SelenideElement DISTRIBUTOR_CONTAINER_UNLINK_BUTTON = $x("//div[@class='distributor-link unlink']");
        public static final SelenideElement UNLINK_ACCOUNT_MODAL_PROCEED_BUTTON = $x("//div[@class='modal-content form']//div[text()='Proceed']");
        public static final SelenideElement AUTHORIZED_DISTRIBUTOR_SWITCH_BUTTON = $x("//div[text()='Authorized distributor']/..//div[@class='toggle-container']");
        public static final SelenideElement AUTHORIZE_ANYWAY_BUTTON = $x("//div[@class='base-btn mr-2 orange-btn'][text()='Authorize Anyway']");
        public static final SelenideElement DISTRIBUTOR_CONTAINER = $x("//div[@class='distributor-container']");
        public static final SelenideElement UPDATE_BUTTON = $x("//div[@class='base-btn mt-4'][text()='Update']");
        public static final SelenideElement REVOKE_PRIVILEGES_BUTTON = $x("//div[@class='base-btn delete-btn'][text()='Revoke Privileges']");
    }

    public static class SwitchButtonStatuses {
        public static final SelenideElement AUTHORIZED_DISTRIBUTOR_TOGGLE_ON = $x("//div[text()='Authorized distributor']/..//span[@class='toggle-handle toggle-handle-on']");
        public static final SelenideElement AUTHORIZED_DISTRIBUTOR_TOGGLE_OFF = $x("//div[text()='Authorized distributor']/..//span[@class='toggle-handle toggle-handle-off']");
    }

    public static class DistributorAccountData {
        public static final String DISTRIBUTOR_ACCOUNT_ID = "ULXK-T2RX";
        public static final String DISTRIBUTOR_ACCOUNT_NAME = "distributor 5% discount test";
        public static final String LINKED_ACCOUNT_DIS = "linked account dis";
        public static final String EMPTY_TEXT = "-";
        public static final String MODAL_WINDOW_TITLE_ATTENTION = "Attention";
        public static final String MODAL_WINDOW_TITLE_REVOKE = "Revoke Distribution Privileges";
    }

    public static class TableRows {
        public static final int DISTRIBUTOR_LIST_FIRST_ROW = 0;
    }

    public static class TableColumns{
        public final static int ACCOUNT_COLUMN = 0;
        public final static int COUNTRY_COLUMN = 1;
        public final static int CREATION_DATE_COLUMN = 2;
        public final static int ACCOUNT_TYPE_COLUMN = 3;
        public final static int DISTRIBUTOR_COLUMN = 4;
    }
}
