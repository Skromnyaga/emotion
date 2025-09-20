package pages.documentation;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.Keys;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.switchTo;
import static utils.CustomFramework.clickAndClear;

public class DocumentationPage {

    private final SelenideElement closeIconNumberVerification = $x("//div[@class='modal-close']");
    private final SelenideElement documentationModule = $x("//a[@href='/documentation']//span[@class='sidebar_item-text'][normalize-space()='Documentation']");
    private final SelenideElement pageTitle = $x("//div[@class='hdr__title']");
    private final SelenideElement editButton = $x("//div[text()='Edit']");
    private final SelenideElement searchInput = $x("//input[@type='text']");
    private final SelenideElement searchResultItem = $x("//div[@class='search-results__item'][text()='Call Center - Standard Price']");
    private final SelenideElement searchResultParent = $x("//div[@class='search-results__parent']");
    private final SelenideElement searchResultContentText = $x("//div[@class='text-editor mce-content-body']");
    private final SelenideElement selectedItem = $x("//div[@class='node__item__text is-selected']");
    private final SelenideElement checkboxPublished = $x("//span[@class='base-checkbox-checkmark base-checkbox-checkmark-mr']");
    private final SelenideElement menuTitleInput = $x("//input[@class='base-input-control']");
    private final SelenideElement saveButton = $x("//div[text()='Save']");
    private final SelenideElement notifyWindow = $x("//div[@class='badge-notify-text']");
    private final SelenideElement secondMatchLink = $x("//div[@class='search-results']//div[2]//div[1]");
    private final SelenideElement matchText = $x("//div[@title='Sadness (Summary)']");

    public SelenideElement getNotifyWindow(String text) {
        return $x(String.format("//*[text()='%s']", text));
    }

    public void openDocumentation() {
        documentationModule.click();
        switchTo().window(1);
        pageTitle
                .shouldBe(visible)
                .shouldHave(text("Emotion Logic Knowledge"));
    }

    public void searchingCallCenter(String searchText) {
        searchInput.sendKeys(searchText);
        searchInput.sendKeys(Keys.ENTER);
    }

    public void checkResultsOfSearching() {
        searchResultItem.shouldBe(visible);
//        searchResultParent.shouldBe(visible);
    }

    public void editSearchedItem(String callCenterText) {
        searchResultItem.click();
        searchResultContentText.shouldHave(text("Docker: 0.36 USD Day/Seat " + "Cloud: 0.01 USD per minute"));
        editButton.click();
        selectedItem.shouldBe(visible);
        checkboxPublished.shouldBe(visible);
        clickAndClear(menuTitleInput);
        menuTitleInput.sendKeys(callCenterText);
        saveButton.click();
        notifyWindow.shouldBe(visible);
        getNotifyWindow("You are working with an inactive version of the document").shouldBe(visible);
        getNotifyWindow("Documentation was successfully updated!").shouldBe(visible);
    }

    public void searchMatchesAndLinks(String searchText) {
        searchInput.sendKeys(searchText);
        searchInput.sendKeys(Keys.ENTER);
    }

    public void checkMatchesAndLinksAndContent() {
        secondMatchLink.shouldBe(visible);
        secondMatchLink.click();
        matchText.shouldBe(visible);
        matchText.shouldHave(text("Sadness (Summary)"));
    }
}
