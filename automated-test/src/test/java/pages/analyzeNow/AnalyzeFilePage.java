package pages.analyzeNow;

import com.codeborne.selenide.SelenideElement;

import java.io.File;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class AnalyzeFilePage {

    private final SelenideElement adminTools = $x("//div[contains(text(),'Admin Tools')]");
    private final SelenideElement researchModule = $x("//span[normalize-space()='Research']");
    private final SelenideElement analyzeFileModule = $x("//a[normalize-space()='Analyze File']");
    private final SelenideElement pageTitle = $x("//div[@class='breadcrumbs__title']");
    private final SelenideElement researchApiKeyDropDown = $x("//div[@aria-label='CAL']");
    private final SelenideElement calApiKey = $x("//li[@id='multiselect-option-e4f69332-1773-41bc-a830-00f4f3200060']");
    private final SelenideElement uploadFileInput = $x("//input[@type='file']");
    private final SelenideElement analyzeButton = $x("//div[text()=' Analyze ']");
    private final SelenideElement analyzeTable = $x("//div[@class='base-table position-relative']");
    private final SelenideElement analyzeData = $x("//div[@class='jse-main svelte-sxaskb']");
    private final SelenideElement loader = $x("//div[@class='d-flex']");


    public void openAnalyzeFileModule() {
        adminTools.click();
        researchModule.click();
        analyzeFileModule.click();
        pageTitle.shouldBe(visible);
        pageTitle.shouldHave(text("Analyze File"));
    }

    public void uploadWavFile() {
        analyzeButton.shouldBe(visible);
        researchApiKeyDropDown.shouldBe(visible);
        researchApiKeyDropDown.click();
        calApiKey.click();
        uploadFileInput.uploadFile(new File("src/main/resources/test1.wav"));
        analyzeButton.doubleClick();
    }

    public void uploadLongWavFile() {
        analyzeButton.shouldBe(visible);
        researchApiKeyDropDown.shouldBe(visible);
        researchApiKeyDropDown.click();
        calApiKey.click();
        uploadFileInput.uploadFile(new File("src/main/resources/test2.wav"));
        analyzeButton.doubleClick();
    }

    public void uploadWebmFile() {
        analyzeButton.shouldBe(visible);
        researchApiKeyDropDown.shouldBe(visible);
        researchApiKeyDropDown.click();
        calApiKey.click();
        uploadFileInput.uploadFile(new File("src/main/resources/RP-ANR-202352311224490.webm"));
        analyzeButton.doubleClick();
    }

    public void checkAnalyzeInformation() {
        analyzeTable.shouldBe(visible);
        analyzeData.shouldBe(visible);
    }
}
