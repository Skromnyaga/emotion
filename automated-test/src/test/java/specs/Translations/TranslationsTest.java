package specs.Translations;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.Test;
import specs.BaseTest;
import utils.CustomFramework;

import static constants.translations.TranslationsConstants.Translations.*;
import static pages.Translations.TranslationsPage.*;


public class TranslationsTest extends BaseTest {

    @Description("")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void checkingTranslationsPage() {
        sidebarBlock.openAdminTools();
        sidebarBlock.openTranslations();
        translationsPage.checkDefaultTableIsVisible();
        translationsPage.selectLanguage(russian);
        translationsPage.getBaseText(0, ENGLISH_BASE_TEXT);
        translationsPage.getNewText(0, RUSSIAN_TRANSLATION_UI);
        translationsPage.clickCopyKey(0);
        //Opening New text input
        translationsPage.clickEditIcon(0);
        //Closing opened New text input
        translationsPage.clickEditIcon(0);
        translationsPage.selectTranslationPage(diamondModulePage);
        translationsPage.getNewText(0, RUSSIAN_TRANSLATION_DIAMOND);
        translationsPage.selectTranslationPage(reportsModulePage);
        translationsPage.getNewText(0, RUSSIAN_TRANSLATION_REPORTS);
        translationsPage.selectTranslationPage(uiModulePage);
        translationsPage.clickLockIcon(3);
        translationsPage.selectLockFilter(onlyLocked);
        translationsPage.getNewText(0, ONLY_LOCKED_TRANSLATION);
        translationsPage.selectLockFilter(onlyUnlocked);
        translationsPage.getNewText(0, RUSSIAN_TRANSLATION_UI);
        translationsPage.clickSendIcon(19);
        CustomFramework.checkPaginator();
    }
}
