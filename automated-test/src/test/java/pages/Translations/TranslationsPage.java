package pages.Translations;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class TranslationsPage {

    private final SelenideElement languageDropDown = $x("//div[text()='Language ']/../..//div[@class='multiselect']");
    public final static SelenideElement englishBase = $x("//li[@id='multiselect-option-en']");
    public final static SelenideElement russian = $x("//li[@id='multiselect-option-ru']");
    public final static SelenideElement spanish = $x("//li[@id='multiselect-option-es']");
    public final static SelenideElement hebrew = $x("//li[@id='multiselect-option-heb']");
    public final static SelenideElement englishUk = $x("//li[@id='multiselect-option-en_gb']");
    public final static SelenideElement polish = $x("//li[@id='multiselect-option-pl']");
    private final SelenideElement editLanguageButton = $x("//div[@class='base-btn w-auto']//*[@data-name='edit.svg']");
    private final SelenideElement addLanguageButton = $x("//div[@class='base-btn'][text()='Add Language']");
    private final SelenideElement translationPage = $x("//div[@class='base-input w-type']");
    public static final SelenideElement uiModulePage = $x("//li[@id='multiselect-option-translations_ui']");
    public static final SelenideElement diamondModulePage = $x("//li[@id='multiselect-option-translations_diamond']");
    public static final SelenideElement reportsModulePage = $x("//li[@id='multiselect-option-translations_reports']");
    private final SelenideElement searchInput = $x("//input[@class='translation-search']");
    private final SelenideElement lockFilterDropDown = $x("//div[@class='base-input w-lock']");
    public static final SelenideElement onlyLocked = $x("//li[@id='multiselect-option-true']");
    public static final SelenideElement onlyUnlocked = $x("//li[@id='multiselect-option-false']");
    private final SelenideElement showOnlyUpdatedUncheckedBox = $x("//span[text()='Show only updated']/..//span[@class='base-checkbox-checkmark base-checkbox-checkmark-mr']");
    private final SelenideElement showOnlyUpdatedCheckedBox = $x("//span[text()='Show only updated']/..//span[@class='base-checkbox-checkmark base-checkbox-checkmark-mr base-checkbox-checkmark-checked']");
    private final SelenideElement addKeyButton = $x("//div[@class='base-btn base-btn-icon']//*[@data-name='add-2.svg']");
    private final SelenideElement table = $x("//div[@class='base-table']");
    private final SelenideElement copyDoneIcon = $x("//div//*[@data-name='copy-done.svg']");
    private final SelenideElement editNewTextInput = $x("//td//input[@class='base-input-control']");
    private final SelenideElement processSendIcon = $x("//div[@class='base-btn base-btn-icon disabled']");

    ElementsCollection tableRow = $$("tbody tr");
    ElementsCollection copyKeyIcon = $$("div tr td:nth-child(1)");
    ElementsCollection baseText = $$("div tr td:nth-child(2)");
    ElementsCollection newText = $$("div tr td:nth-child(3)");
    ElementsCollection editIcon = $$("tr > td > div > div:nth-child(1) > svg");
    ElementsCollection lockIcon = $$("tr > td > div > div:nth-child(2) > svg");
    ElementsCollection sendIcon = $$("tr > td > div > div:nth-child(3) > div > svg");

    @Step("Checks that there is no Base Text when the table is opened for the first time")
    public void checkDefaultTableIsVisible() {
        table.shouldBe(visible).shouldNotHave(text("Base text"));
    }

    @Step("Selects language and check first table string keyword translation")
    public void selectLanguage(SelenideElement language) {
        languageDropDown.click();
        language.click();
    }

    @Step("Selects language translation page and check first table string keyword")
    public void selectTranslationPage(SelenideElement translationModule) {
        translationPage.click();
        translationModule.click();
    }

    @Step("Selects lock filter and check first table string keyword")
    public void selectLockFilter(SelenideElement lockFilter) {
        lockFilterDropDown.click();
        lockFilter.click();
    }

    @Step("Clicks Key copy icon")
    public void clickCopyKey(int index) {
        copyKeyIcon.get(index).click();
        copyDoneIcon.shouldBe(visible);
    }

    @Step("Takes text from Base text column")
    public void getBaseText(int index, String text) {
        baseText.get(index).shouldHave(text(text));
    }

    @Step("Takes text from New text column")
    public void getNewText(int index, String text) {
        newText.get(index).shouldHave(text(text));
    }

    @Step("Clicks Edit icon")
    public void clickEditIcon(int index) {
        editIcon.get(index).click();
    }

    @Step("Clicks Lock key icon")
    public void clickLockIcon(int index) {
        lockIcon.get(index).click();
    }

    @Step("Clicks Send to translate icon")
    public void clickSendIcon(int index) {
        sendIcon.get(index).click();
        processSendIcon.shouldBe(visible);
    }

    @Step("Fills the New text input")
    public void fillNewTextInput(String text) {
        editNewTextInput.shouldBe(visible);
        editNewTextInput.sendKeys(text);
    }
}
