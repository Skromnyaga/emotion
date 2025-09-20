package pages.administrationSettings.applicationType;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static utils.CustomFramework.clickAndClear;

public class ApplicationTypePage {

    private final SelenideElement nameInput = $x("//div[text()='Name ']/../..//input[@class='base-input-control']");
    private final SelenideElement plugNameInput = $x("//div[text()='Plug Name ']/../..//input[@class='base-input-control']");
    private final SelenideElement serviceNameInput = $x("//div[text()='Service Name ']/../..//input[@class='base-input-control']");
    private final SelenideElement licenseNumberInput = $x("//div[text()='License Number ']/../..//input[@class='base-input-control']");
    private final SelenideElement sttPriceInput = $x("//div[text()='STT Price ']/../..//input[@class='base-input-control']");
    private final SelenideElement chatGptPriceInput = $x("//div[text()='Chat Gpt Price (per minute) ']/../..//input[@class='base-input-control']");
    private final SelenideElement cloudPricePerUnitInput = $x("//div[@class='col']//div[text()='Cloud']/..//div[text()='Price per unit - Cloud ']/../..//input[@class='base-input-control']");
    private final SelenideElement dockerPricePerMinuteInput = $x("//div[@class='col']//div[text()='Docker']/..//div[text()='Price per unit - Docker ']/../..//input[@class='base-input-control']");
    private final SelenideElement diamondEmotionsInput = $x("//div[text()='Diamond Emotions ']/../..//input[@class='base-input-control']");
    private final SelenideElement riskEmotionPlayerInput = $x("//div[text()='Risk/Emotion Player ']/../..//input[@class='base-input-control']");
    private final SelenideElement loveReportInput = $x("//div[text()='Love Report ']/../..//input[@class='base-input-control']");
    private final SelenideElement metaDataInput = $x("//div[text()='Meta Data ']/../..//input[@class='base-input-control']");
    private final SelenideElement extendedDatasetInput = $x("//div[text()='Misc. Extended Datasets ']/../..//input[@class='base-input-control']");
    private final SelenideElement objectiveEmotionsInput = $x("//div[text()='Objective Emotions ']/../..//input[@class='base-input-control']");
    private final SelenideElement riskReportInput = $x("//div[text()='Risk Report ']/../..//input[@class='base-input-control']");
    private final SelenideElement callSummaryInput = $x("//div[text()='Call Summary ']/../..//input[@class='base-input-control']");
    private final SelenideElement subjectiveEmotionsInput = $x("//div[text()='Subjective Emotions ']/../..//input[@class='base-input-control']");
    private final SelenideElement summaryIndicationsInput = $x("//div[text()='Summary Indications ']/../..//input[@class='base-input-control']");
    private final SelenideElement coreCompetenciesValuesInput = $x("//div[text()='Core Competencies & Values ']/../..//input[@class='base-input-control']");
    private final SelenideElement saveButton = $x("//*[text()='Save']");

    public void fillingApplicationTypeInputs(String name, String plugName, String serviceName, String licenseNumber, String sttPrice) {
        setInputValue(nameInput, name);
        setInputValue(plugNameInput, plugName);
        setInputValue(serviceNameInput, serviceName);
        setInputValue(licenseNumberInput, licenseNumber);
        setInputValue(sttPriceInput, sttPrice);
    }

    private void setInputValue(SelenideElement inputField, String value) {
        executeJavaScript("arguments[0].value = ''; arguments[0].dispatchEvent(new Event('input'));", inputField);
        inputField.sendKeys(value);
    }

    public void fillingCloudInputs(String cloudPricePerUnit) {
        setInputValue(cloudPricePerUnitInput, cloudPricePerUnit);
    }

    public void fillingDockerInputs(String dockerPricePerUnit) {
        setInputValue(dockerPricePerMinuteInput, dockerPricePerUnit);
    }

    public void clearPricePerUnitInputs() {
        clickAndClear(cloudPricePerUnitInput);
        clickAndClear(dockerPricePerMinuteInput);
    }

    public void fillDatasetsInputs(String diamondEmotions, String riskEmotionPlayer) {
        setInputValue(diamondEmotionsInput, diamondEmotions);
        setInputValue(riskEmotionPlayerInput, riskEmotionPlayer);
        setInputValue(loveReportInput, riskEmotionPlayer);
        setInputValue(metaDataInput, riskEmotionPlayer);
        setInputValue(extendedDatasetInput, riskEmotionPlayer);
        setInputValue(objectiveEmotionsInput, riskEmotionPlayer);
        setInputValue(riskReportInput, riskEmotionPlayer);
        setInputValue(callSummaryInput, riskEmotionPlayer);
        setInputValue(subjectiveEmotionsInput, riskEmotionPlayer);
        setInputValue(summaryIndicationsInput, riskEmotionPlayer);
        setInputValue(coreCompetenciesValuesInput, riskEmotionPlayer);
    }

    public void clearDatasetInputs() {
        clickAndClear(diamondEmotionsInput);
        clickAndClear(riskEmotionPlayerInput);
        clickAndClear(loveReportInput);
        clickAndClear(metaDataInput);
        clickAndClear(extendedDatasetInput);
        clickAndClear(objectiveEmotionsInput);
        clickAndClear(riskReportInput);
        clickAndClear(callSummaryInput);
        clickAndClear(subjectiveEmotionsInput);
        clickAndClear(summaryIndicationsInput);
        clickAndClear(coreCompetenciesValuesInput);
    }
}