package pages.adminTools.emailBroadcast;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static utils.CustomFramework.clickAndClear;

public class EmailBroadcastPage {

    private final SelenideElement paginator = $x("//div[@class='d-flex justify-content-between my-3']//div[@class='d-flex flex-row']");
    private final SelenideElement paginatorNextPageButton = $x("//div[@class='pagination-btn']");
    private final SelenideElement accountTypeFilterDropDown = $x("//div[@class='multiselect'][@aria-label='Account Type']");
    private final SelenideElement basicTypeAccount = $x("//li[@id='multiselect-option-673aa8d2-d536-11ed-a0cf-06c922ae76f5']");
    private final SelenideElement dateFilterFrom = $x("//input[@placeholder='From']");
    private final SelenideElement dateFilterTo = $x("//input[@placeholder='To']");
    private final SelenideElement firstDateOfMonth = $x("//div[@class='dp__cell_inner dp__pointer dp__date_hover dp__today']");
    private final SelenideElement selectDateButton = $x("//span[@class='dp__action dp__select']");
    private final SelenideElement countryFilterDropDown = $x("//input[@class='multiselect-search']");
    private final SelenideElement swedenCountryFilter = $x("//li[@id='multiselect-option-SE']");
    private final SelenideElement clearFilterButton = $x("//span[@class='multiselect-clear-icon']");
    private final SelenideElement searchInput = $x("//div[@class='d-flex position-relative w-100']//input[@type='text']");
    private final SelenideElement accountFilterColumn = $x("//div[@class='base-table-th'][normalize-space()='Account']");
    private final SelenideElement countryFilterColumn = $x("//div[@class='base-table-th'][normalize-space()='Country']");
    private final SelenideElement creationDateFilterColumn = $x("//div[@class='base-table-th'][normalize-space()='Creation Date']");
    private final SelenideElement accountTypeFilterColumn = $x("//div[@class='base-table-th'][normalize-space()='Account Type']");
    private final SelenideElement permLevelFilterColumn = $x("//div[@class='base-table-th'][normalize-space()='Perm. Level']");
    private final SelenideElement nmsOrg = $x("//div[@class='d-flex align-items-center status-wrapper'][text()=' NMS']");
    private final SelenideElement selectAllCheckbox = $x("//th//span[@class='base-checkbox-checkmark']");
    private final SelenideElement checkboxTestOrg = $x("//div[text()=' New unique organization test name']/../..//span[@class='base-checkbox-checkmark']");
    private final SelenideElement sendButton = $x("//div[@class='base-btn btn-send'][text()='Send']");
    private final SelenideElement emailBroadcastModalWindow = $x("//div[@class='modal-content email-broadcast-modal']");
    private final SelenideElement subjectInput = $x("//div[@class='modal-content email-broadcast-modal']");
    private final SelenideElement bodyTextArea = $x("//body[@class='mce-content-body ']");
    private final SelenideElement replacementsBlock = $x("//div[@class='col-auto']");
    private final SelenideElement signatureTemplateDropdown = $x("//div[text()='Template ']/../..//div[@class='multiselect']");
    private final SelenideElement signatureTemplate = $x("//li[@id='multiselect-option-4bab114a-2bb0-11ee-a737-06233d0439c7']//span[contains(text(),'Signature Template')]");

    public void checkingFiltersAndPaginator(String orgName) {
        selectAllCheckbox.shouldBe(visible);
        accountTypeFilterDropDown.click();
        basicTypeAccount.click();
        checkboxTestOrg.shouldBe(visible);
        dateFilterFrom.click();
        firstDateOfMonth.click();
        selectDateButton.click();
        nmsOrg.shouldNotBe(visible);
        refresh();
        dateFilterTo.click();
        firstDateOfMonth.click();
        selectDateButton.click();
        nmsOrg.shouldNotBe(visible);
        refresh();
        countryFilterDropDown.shouldBe(visible);
        searchInput.shouldBe(visible);
        accountFilterColumn.shouldBe(visible);
        countryFilterColumn.shouldBe(visible);
        creationDateFilterColumn.shouldBe(visible);
        accountTypeFilterColumn.shouldBe(visible);
        permLevelFilterColumn.shouldBe(visible);
        paginator.shouldBe(visible);
        countryFilterDropDown.click();
        swedenCountryFilter.click();
        checkboxTestOrg.shouldBe(visible);
        clearFilterButton.click();
        searchInput.sendKeys(orgName);
        nmsOrg.shouldBe(visible);
        clickAndClear(searchInput);
    }

    public void openingBroadcastModal(String companyName) {
        searchInput.sendKeys(companyName);
        checkboxTestOrg.shouldBe(visible);
        checkboxTestOrg.click();
        sendButton.click();
    }

    public void checkingBroadcastModal() {
        emailBroadcastModalWindow.shouldBe(visible);
        emailBroadcastModalWindow.shouldHave(text("Email Broadcast"));
        subjectInput.shouldBe(visible);
        switchTo().frame(0);
        bodyTextArea.shouldBe(visible);
        switchTo().parentFrame();
        replacementsBlock.shouldBe(visible);
        replacementsBlock.shouldHave(text("{{organization.name}}"));
    }

    public void checkSignatureTemplateDropdown() {
        signatureTemplateDropdown.click();
        signatureTemplate.shouldBe(visible);
    }
}
