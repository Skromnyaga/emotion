package specs.customerSupport;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.*;
import specs.BaseTest;

import static specs.BaseConstant.CustomerSupportInformation.TICKET_MESSAGE;
import static specs.BaseConstant.CustomerSupportInformation.TICKET_SUBJECT;
import static specs.BaseConstant.LoginInformation.*;

public class CustomerSupportTest extends BaseTest {

    @Description("Creating new ticket, check it, replying to ticket, check reply, logout from user acc and login to admin acc, reply from admin acc and check reply, and close ticket")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void creatingAndReplyTicket() {
        loginPage.logout();
        loginPage.login(DEFAULT_USER_LOGIN, DEFAULT_USER_PASS);
        sidebarBlock.openingCustomerSupport();
        customerSupportPage.addTicket(TICKET_SUBJECT, TICKET_MESSAGE);
        customerSupportPage.checkCreatedTicket();
        customerSupportPage.replyToTicket(TICKET_MESSAGE);
        customerSupportPage.checkReplyIsDisplayed();
        loginPage.logout();
        loginPage.loginAdminAccount(LOGIN, PASSWORD);
        customerSupportPage.checkFollowingTicket();
        customerSupportPage.checkClosedTicketButtonsIsDisabled();
        customerSupportPage.replyFromAdmin(TICKET_MESSAGE);
        customerSupportPage.checkReplyFromAdmin();
    }

    @Description("Creating new ticket with empty fields")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void creatingTicketWithEmptyFields() {
        sidebarBlock.openingCustomerSupport();
        customerSupportPage.addTicketWithEmptyFields();
    }

    @Description("ND-944; https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-944")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkCountOfBadge() {
        loginPage.logout();
        loginPage.login(DEFAULT_USER_LOGIN, DEFAULT_USER_PASS);
        sidebarBlock.openingCustomerSupport();
        customerSupportPage.addTicket(TICKET_SUBJECT, TICKET_MESSAGE);
        loginPage.logout();
        loginPage.loginAdminAccount(LOGIN, PASSWORD);
        sidebarBlock.openingCustomerSupportManagement();
        customerSupportPage.checkBadgeSumStart();
        customerSupportPage.replyFromAdmin(TICKET_MESSAGE);
        customerSupportPage.checkReplyFromAdmin();
        customerSupportPage.checkBadgeSumAfterTicketIsClosed();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1275")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void markTicketAsNoRequired() {
        loginPage.logout();
        loginPage.login(DEFAULT_USER_LOGIN, DEFAULT_USER_PASS);
        sidebarBlock.openingCustomerSupport();
        customerSupportPage.addTicket(TICKET_SUBJECT, TICKET_MESSAGE);
        loginPage.logout();
        loginPage.login(LOGIN, PASSWORD);
        sidebarBlock.openingCustomerSupportManagement();
        customerSupportPage.openCreatedTicket();
        customerSupportPage.checkCreatedTicket();
        customerSupportPage.tickNoRequiredTicketCheckbox();
        customerSupportPage.checkNoRequiredTicketIsDisappear();
        customerSupportPage.checkBadgeSumAfterTicketIsClosed();
        sidebarBlock.openingCustomerSupport();
        loginPage.logout();
        loginPage.login(DEFAULT_USER_LOGIN, DEFAULT_USER_PASS);
        sidebarBlock.openingCustomerSupport();
        customerSupportPage.checkCreatedTicket();
        customerSupportPage.closeCustomerSupportTicket();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1586")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingTicketIsVisibleForAllUsers() {
        loginPage.logout();
        loginPage.login(LOGIN, PASSWORD);
        sidebarBlock.openingCustomerSupport();
        customerSupportPage.addTicket(TICKET_SUBJECT, TICKET_MESSAGE);
        customerSupportPage.checkCreatedTicketLineIsVisible();
        loginPage.logout();
        loginPage.login(LOGIN_WITHOUT_JSON_READ_PERMISSION, PASSWORD_WITHOUT_JSON_READ_PERMISSION);
        sidebarBlock.openingCustomerSupport();
        customerSupportPage.checkCreatedTicketLineIsVisible();
        customerSupportPage.closeTicket();
    }
}