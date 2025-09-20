package pages.administrationSettings.roles;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static utils.CustomFramework.clickAndClear;

public class RolesPage {

    private final SelenideElement adminTools = $x("//div[contains(text(),'Admin Tools')]");
    private final SelenideElement sidebarAdminSettings = $x("//span[normalize-space()='Settings']");
    private final SelenideElement roles = $x("//a[normalize-space()='Roles']");
    private final SelenideElement pageTitle = $x("//div[@class='breadcrumbs__title']");
    private final SelenideElement permissionsSearchFilter = $x("(//input[@class='base-input-control'])[2]");
    private final SelenideElement systemAdminPermission = $x("//span[normalize-space()='Roles - System Admin']");
    private final SelenideElement siteAdminPermission = $x("//span[normalize-space()='Admin Site Access']");
    private final SelenideElement systemAdminRole = $x("//div[contains(text(),'System Admin')]");
    private final SelenideElement systemOperatorRole = $x("//div[contains(text(),'System Operator')]");
    private final SelenideElement organizationAdminRole = $x("//div[contains(text(),'Organization Admin')]");
    private final SelenideElement organizationUserRole = $x("//div[contains(text(),'Organization User')]");
//    private final SelenideElement accountsRole = $x("//div[contains(text(),'Accounts')]"); //production role
    private final SelenideElement licenseManagerRole = $x("//div[contains(text(),'License Manager')]");
    private final SelenideElement productManagerRole = $x("//div[contains(text(),'Product Manager')]");
    private final SelenideElement accountManagerRole = $x("//div[contains(text(),'Account Manager')]");
    private final SelenideElement documentationEditorRole = $x("//div[contains(text(),'Documentation Editor')]");
    private final SelenideElement customerSupportRole = $x("//div[contains(text(),'Customer Support')]");
    private final SelenideElement closeButton = $x("//*[text()='Close']");

    public void openRolesModule() {
        adminTools.click();
        sidebarAdminSettings.click();
        roles.click();
        pageTitle.shouldBe(visible);
    }

    public void checkRolesIsDisplayed() {
        systemAdminRole.shouldBe(visible);
        systemOperatorRole.shouldBe(visible);
        organizationAdminRole.shouldBe(visible);
        organizationUserRole.shouldBe(visible);
        licenseManagerRole.shouldBe(visible);
        productManagerRole.shouldBe(visible);
        accountManagerRole.shouldBe(visible);
        documentationEditorRole.shouldBe(visible);
        customerSupportRole.shouldBe(visible);
    }

    public void checkRolesIsClickable(String systemAdmin) {
        systemAdminRole.click();
        permissionsSearchFilter.shouldBe(visible);
        permissionsSearchFilter.sendKeys(systemAdmin);
        systemAdminPermission.shouldBe(visible);
        siteAdminPermission.shouldNotBe(visible);
        clickAndClear(permissionsSearchFilter);
        siteAdminPermission.shouldBe(visible);
        closeButton.click();

        systemOperatorRole.click();
        closeButton.click();

        organizationAdminRole.click();
        closeButton.click();

        organizationUserRole.click();
        closeButton.click();

//        accountsRole.click(); //production role
//        closeButton.click();

        licenseManagerRole.click();
        closeButton.click();

        productManagerRole.click();
        closeButton.click();

        accountManagerRole.click();
        closeButton.click();

        documentationEditorRole.click();
        closeButton.click();

        customerSupportRole.click();
        closeButton.click();
    }
}