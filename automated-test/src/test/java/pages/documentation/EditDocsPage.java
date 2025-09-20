package pages.documentation;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.Keys;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class EditDocsPage {

    private final SelenideElement adminTools = $x("//div[contains(text(),'Admin Tools')]");
    private final SelenideElement documentationModule = $x("//*[text()='Documentation']");
    private final SelenideElement documentationHeaderTitle = $x("//div[@class='hdr__title']");
    private final SelenideElement documentationManagerModule = $x("(//span[text()='Documentation'])[2]");
    private final SelenideElement pageTitle = $x("//div[@class='breadcrumbs__title']");

    private final SelenideElement editDocs = $x("//a[normalize-space()='Edit docs']");
    private final SelenideElement addFolderIcon = $x("(//*[name()='svg'][@data-name='add-doc.svg'])[2]");
    private final SelenideElement publishedCheckbox = $x("//span[@class='base-checkbox-checkmark base-checkbox-checkmark-mr']");
    private final SelenideElement menuTitleInput = $x("(//input[@type='text'])[1]");
    private final SelenideElement nameInput = $x("(//input[@type='text'])[2]");
    private final SelenideElement codeInput = $x("(//input[@type='text'])[3]");
    private final SelenideElement searchTagsInput = $x("(//input[@type='text'])[4]");
    private final SelenideElement editorModeSwitchButton = $x("//div[@class='toggle toggle-on']");
    private final SelenideElement saveButton = $x("//*[text()='Save']");
    private final SelenideElement deleteButton = $x("//*[text()='Delete']");
    private final SelenideElement applyButton = $x("//*[text()='Apply']");
    private final SelenideElement versionsButton = $x("//*[text()='Versions']");
    private final SelenideElement makeActiveButton = $x("//*[text()='Make Active']");
    private final SelenideElement popupAttentionText = $x("//div[contains(text(),'Make this version active?')]");
    private final SelenideElement popupAttentionDeleteText = $x("//div[contains(text(),'Are you sure you want to delete documentation? All sub-documents will be deleted too.')]");
    private final SelenideElement yesButton = $x("//*[text()='Yes']");
    private final SelenideElement versionsModalWindow = $x("//div[@class='body attention-modal-text']");
    private final SelenideElement chooseDocumentVersion = $x("(//div[@class='base-btn w-auto'])[1]");
    private final SelenideElement warningTextInactiveVersion = $x("//div[normalize-space()='You are working with an inactive version of the document']");
    private final SelenideElement textArea = $x("//body[@id='tinymce']");
    private final SelenideElement disabledEditorTextArea = $x("//textarea[@type='text']");
    private final SelenideElement notifyWindow = $x("//div[@class='badge-notify-text']");
    private final SelenideElement errorTextEmptyInputs = $x("//*[text()='This field is required!']");
    private final SelenideElement editButton = $x("//div[text()='Edit']");
    private final SelenideElement versionName = $x("//div[normalize-space()='initial']");

    public void openDocumentationEditDocs() {
        adminTools.click();
        documentationModule.click();
        editDocs.click();
        pageTitle.shouldBe(visible);
    }

    public void openDocumentation() {
        documentationManagerModule.click();
        documentationHeaderTitle.shouldBe(visible);
        documentationHeaderTitle.shouldHave(text("Emotion Logic Knowledge"));
    }

    public void createNewFolder(String menuTitleDocumentation, String nameDocumentation, String codeDocumentation, String searchTagsDocumentation, String textAreaDocumentation) {
        addFolderIcon.click();
        switchTo().frame(0);
        textArea.shouldBe(visible);
        switchTo().parentFrame();
        menuTitleInput.sendKeys(menuTitleDocumentation);
        nameInput.sendKeys(nameDocumentation);
        codeInput.sendKeys(codeDocumentation);
        searchTagsInput.sendKeys(searchTagsDocumentation);
        switchTo().frame(0);
        textArea.sendKeys(textAreaDocumentation);
        switchTo().parentFrame();
        saveButton.click();
    }

    public void createDocumentationVersion(String nameDocumentation) {
        switchTo().frame(0);
        textArea.sendKeys(nameDocumentation);
        switchTo().parentFrame();
        saveButton.click();
        notifyWindow.shouldBe(visible);
        notifyWindow.shouldHave(text("Documentation was successfully updated!"));
    }

    public void checkFolderIsCreated() {
        deleteButton.shouldBe(visible);
        versionsButton.shouldBe(visible);
    }

    public void checkDocumentVersions() {
        versionsButton.click();
        versionsModalWindow.shouldBe(visible);
        chooseDocumentVersion.click();
        warningTextInactiveVersion.shouldBe(visible);
    }

    public void makeActiveVersion() {
        makeActiveButton.click();
        popupAttentionText.shouldBe(visible);
        yesButton.click();
        notifyWindow.shouldBe(visible);
        notifyWindow.shouldHave(text("Active version was changed"));
    }

    public void checkEditorMode() {
        editorModeSwitchButton.click();
        disabledEditorTextArea.shouldBe(visible);
        publishedCheckbox.click();
    }

    public void deleteCreatedFolder() {
        deleteButton.click();
        popupAttentionDeleteText.shouldBe(visible);
        popupAttentionDeleteText.shouldHave(text("Are you sure you want to delete documentation? All sub-documents will be deleted too."));
        applyButton.click();
        notifyWindow.shouldBe(visible);
        notifyWindow.shouldHave(text("Documentation was successfully deleted!"));
    }

    public void createNewFolderWithEmptyFields() {
        addFolderIcon.click();
        saveButton.click();
        errorTextEmptyInputs.shouldBe(visible);
    }

    public void checkWarningPopupWithEmptyBody(String nameDocumentation, String codeDocumentation) {
        nameInput.sendKeys(nameDocumentation);
        codeInput.sendKeys(codeDocumentation);
        codeInput.sendKeys(Keys.TAB);
        switchTo().frame(0);
        textArea.shouldBe(visible);
        switchTo().parentFrame();
        saveButton.click();
        notifyWindow.shouldBe(visible);
        notifyWindow.shouldHave(text("Please add some text to the body"));
    }

    public void checkEditButton() {
        editButton.click();
        versionsButton.click();
        versionName.shouldHave(text("initial"));
    }
}