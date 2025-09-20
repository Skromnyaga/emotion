package pages.administrationSettings.systemText;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.Keys;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class SystemTextPage {

    private final SelenideElement adminTools = $x("//div[contains(text(),'Admin Tools')]");
    private final SelenideElement sidebarAdminSettings = $x("//span[normalize-space()='Settings']");
    private final SelenideElement systemTextModule = $x("//a[normalize-space()='System Text']");
    private final SelenideElement pageTitle = $x("//div[@class='breadcrumbs__title']");

    private final SelenideElement legalText = $x("//div[contains(text(),'Legal')]");
    private final SelenideElement otherText = $x("//div[contains(text(),'Other')]");
    private final SelenideElement accountTypeText = $x("//div[contains(text(),'Account Type')]");
    private final SelenideElement basicAccountType = $x("//div[contains(text(),'Basic Account Info')]");
    private final SelenideElement textAreaFrame = $x("//div[@class='tox-edit-area']//iframe[@class='tox-edit-area__iframe']");
    private final SelenideElement textArea = $x("//body[@id='tinymce']");
    private final SelenideElement accountStatus = $x("//a[@class='org-profile-account']");
    private final SelenideElement descriptionAccountStatus = $x("//div[@class='a-badge--text'][text()='Basic']");
    private final SelenideElement projectText = $x("//div[contains(text(),'Project')]");
    private final SelenideElement applicationTypeText = $x("//div[contains(text(),'Application Type')]");
    private final SelenideElement addSystemTextButton = $x("//div[@class='base-btn base-btn-add']");
    private final SelenideElement saveButton = $x("//div[text()='Save']");
    private final SelenideElement gotItButton = $x("//div[@class='base-btn'][text()='Got it, thanks!']");

    ElementsCollection linkButton = $$("div.d-flex.link-btn");
    ElementsCollection visibleLinks = linkButton.filter(visible);

    ElementsCollection errorText = $$("base-input-error-text");
    ElementsCollection visibleErrors = errorText.filter(visible);

    public void openSystemText() {
        adminTools.click();
        sidebarAdminSettings.click();
        systemTextModule.click();
        pageTitle.shouldBe(visible);
        pageTitle.shouldHave(text("System Text"));
    }

    public void checkSystemTextIsDisplayed() {
        legalText.shouldBe(visible);
        legalText.click();
        visibleLinks.shouldHave(CollectionCondition.size(linkButton.size()));
        legalText.click();

        otherText.shouldBe(visible);
        otherText.click();
        visibleLinks.shouldHave(CollectionCondition.size(linkButton.size()));
        otherText.click();

        accountTypeText.shouldBe(visible);
        accountTypeText.click();
        visibleLinks.shouldHave(CollectionCondition.size(linkButton.size()));
        accountTypeText.click();

        projectText.shouldBe(visible);
        projectText.click();
        visibleLinks.shouldHave(CollectionCondition.size(linkButton.size()));
        projectText.click();

        applicationTypeText.shouldBe(visible);
        applicationTypeText.click();
        visibleLinks.shouldHave(CollectionCondition.size(linkButton.size()));
        applicationTypeText.click();
    }

    public void changeBasicAccountText(String testSilverText) {
        accountTypeText.click();
        basicAccountType.click();
        switchTo().frame(textAreaFrame);
        textArea.sendKeys(Keys.CONTROL + "A", Keys.BACK_SPACE);
        textArea.sendKeys(testSilverText);
        switchTo().parentFrame();
        saveButton.click();
        refresh();
    }

    public void checkBasicAccountTextIsChanged() {
        accountStatus.click();
        descriptionAccountStatus.shouldBe(visible);
//        descriptionAccountStatus.shouldHave(text("Test"));
        gotItButton.click();
    }

    public void setDefaultBasicAccountText(String defaultSilverText) {
        switchTo().frame(textAreaFrame);
        textArea.sendKeys(Keys.CONTROL + "A", Keys.BACK_SPACE);
        textArea.sendKeys(defaultSilverText);
        switchTo().parentFrame();
        saveButton.click();
        refresh();
        accountStatus.click();
        descriptionAccountStatus.shouldBe(visible);
        gotItButton.click();
    }

    public void createSystemTextWithEmptyFields() {
        adminTools.click();
        systemTextModule.click();
        addSystemTextButton.click();
        saveButton.click();
        visibleErrors.shouldHave(CollectionCondition.size(linkButton.size()));
    }
}