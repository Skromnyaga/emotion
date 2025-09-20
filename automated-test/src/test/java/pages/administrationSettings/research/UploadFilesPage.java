package pages.administrationSettings.research;

import com.codeborne.selenide.SelenideElement;

import java.io.File;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class UploadFilesPage {

    private final SelenideElement adminTools = $x("//div[contains(text(),'Admin Tools')]");
    private final SelenideElement sidebarResearch = $x("//span[normalize-space()='Research']");
    private final SelenideElement uploadFilesModule = $x("//a[normalize-space()='Upload Files']");
    private final SelenideElement pageTitle = $x("//div[@class='breadcrumbs__title']");
    private final SelenideElement testFolder = $x("//div[@class='tr level1 has-children collapsed state-']//div[@class='tr__collapse']//*[name()='svg']");
    private final SelenideElement folderInsideTestFolder = $x("//div[@class='sfb__tree__item__text'][normalize-space()='Inside']");
    private final SelenideElement uploadButton = $x("//input[@type='file']");
    private final SelenideElement uploadedFile = $x("//td[normalize-space()='test1.wav']");
    private final SelenideElement deleteButton = $x("//div[@class='cursor-pointer']//*[name()='svg']//*[name()='path' and contains(@class,'fill')]");
    private final SelenideElement iUnderstandField = $x("//input[@class='base-input-control']");
    private final SelenideElement applyButton = $x("//div[normalize-space()='Apply']");


    public void openUploadFilesModule() {
        adminTools.click();
        sidebarResearch.click();
        uploadFilesModule.click();
        pageTitle.shouldBe(visible);
        pageTitle.shouldHave(text("Analyze File"));
    }

    public void uploadWavFile() {
        testFolder.click();
        folderInsideTestFolder.click();
        uploadButton.uploadFile(new File("src/main/resources/test1.wav"));
        uploadedFile.shouldBe(visible);
        uploadedFile.shouldHave(text("test1"));
    }

    public void deleteUploadedFile() {
        uploadedFile.click();
        deleteButton.click();
        iUnderstandField.sendKeys("I understand");
        applyButton.click();
        uploadedFile.shouldNotBe(visible);
    }

    public void uploadingFileAfterDeleting() {
        uploadButton.uploadFile(new File("src/main/resources/test1.wav"));
        uploadedFile.shouldBe(visible);
        uploadedFile.shouldHave(text("test1"));
    }
}