package pages.documentation;

import com.codeborne.selenide.SelenideElement;

import java.io.File;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class ImagePage {

    private final SelenideElement adminTools = $x("//div[contains(text(),'Admin Tools')]");
    private final SelenideElement documentationModule = $x("//*[text()='Documentation']");
    private final SelenideElement pageTitle = $x("//div[@class='breadcrumbs__title']");

    private final SelenideElement editDocs = $x("//a[normalize-space()='Edit docs']");
    private final SelenideElement testFolder = $x("//div[contains(text(),'test1111')]");
    private final SelenideElement collapseIcon = $x("(//div[@class='node__collapse'])[2]");
    private final SelenideElement addFolderIcon = $x("(//*[name()='svg'][@data-name='add-doc.svg'])[2]");
    private final SelenideElement publishedCheckbox = $x("//span[@class='base-checkbox-checkmark base-checkbox-checkmark-mr']");
    private final SelenideElement menuTitleInput = $x("(//input[@type='text'])[1]");
    private final SelenideElement nameInput = $x("(//input[@type='text'])[2]");
    private final SelenideElement codeInput = $x("(//input[@type='text'])[3]");
    private final SelenideElement searchTagsInput = $x("(//input[@type='text'])[4]");
    private final SelenideElement editorModeSwitchButton = $x("//div[@class='toggle toggle-on']");
    private final SelenideElement saveButton = $x("//*[text()='Save']");
    private final SelenideElement backButton = $x("//*[text()='Back']");
    private final SelenideElement deleteButton = $x("//*[text()='Delete']");
    private final SelenideElement versionsButton = $x("//*[text()='Versions']");
    private final SelenideElement makeActiveButton = $x("//*[text()='Make Active']");
    private final SelenideElement popupAttentionText = $x("//div[contains(text(),'Make this version active?')]");
    private final SelenideElement yesButton = $x("//*[text()='Yes']");
    private final SelenideElement versionsModalWindow = $x("//div[@class='body attention-modal-text']");
    private final SelenideElement chooseDocumentVersion = $x("(//div[@class='base-btn w-auto'])[1]");
    private final SelenideElement warningTextInactiveVersion = $x("//div[normalize-space()='You are working with an inactive version of the document']");

    private final SelenideElement images = $x("//a[normalize-space()='Images']");
    private final SelenideElement addImageButton = $x("//div[@class='base-btn base-btn-add']");
    private final SelenideElement imageDragAndDropArea = $x("//input[@type='file']");
    private final SelenideElement editImageIcon = $x("(//div[@class='cursor-pointer custom-icon'])[1]");
    private final SelenideElement replaceImageIcon = $x("(//div[@class='cursor-pointer custom-icon orange'])[1]");
    private final SelenideElement deleteImageIcon = $x("(//div[@class='cursor-pointer custom-icon'])[2]");
    private final SelenideElement applyButton = $x("//*[text()='Apply']");
    private final SelenideElement tagsInput = $x("(//input[@type='text'])[2]");
    private final SelenideElement addTagIcon = $x("//div[@class='ml-1 tag-icon']");
    private final SelenideElement uploadedImage = $x("(//div[@class='image-preview'])[1]");

    private final SelenideElement tagColumn = $x("//tbody//tr//td[3]//div[@class='d-flex flex-row align-items-center']");
    private final SelenideElement errorText = $x("//div[@class='base-input-error-text']");

    public void openDocumentationImage() {
        adminTools.click();
        documentationModule.click();
        images.click();
        pageTitle.shouldBe(visible);
    }

    public void uploadImage(String hashtagImage) {
        addImageButton.click();
        imageDragAndDropArea.uploadFile(new File("src/main/resources/top2v.jpg"));
        tagsInput.sendKeys(hashtagImage);
        addTagIcon.click();
        saveButton.click();
    }

    public void checkUploadedImage() {
        uploadedImage.shouldBe(visible);
        pageTitle.shouldBe(visible);
        pageTitle.shouldHave(text("Images"));
    }

    public void addTagForImage(String secondHashtagImage) {
        editImageIcon.click();
        tagsInput.sendKeys(secondHashtagImage);
        saveButton.click();
    }

    public void replaceUploadedImage() {
        replaceImageIcon.click();
        imageDragAndDropArea.uploadFile(new File("src/main/resources/testImage.jpg"));
        saveButton.click();
    }

    public void deleteUploadedImage() {
        deleteImageIcon.click();
        applyButton.click();
        tagColumn.shouldNotHave(text(" #TEST"));
    }

    public void addImageWithEmptyFields() {
        addImageButton.click();
        saveButton.click();
    }

    public void checkDisplayedErrorText() {
        errorText.shouldBe(visible);
        errorText.shouldHave(text("This field is required!"));
    }
}