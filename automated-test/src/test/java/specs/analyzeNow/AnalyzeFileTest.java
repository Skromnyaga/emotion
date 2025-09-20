package specs.analyzeNow;

import com.codeborne.selenide.Configuration;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.Test;
import specs.BaseTest;


public class AnalyzeFileTest extends BaseTest {

    @Description("Opening Research - Analyze File and upload .wav file to analyze it")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void creatingAnalyzeFile() {
        Configuration.timeout = 40000;
        sidebarBlock.openingAnalyzeNow();
        sidebarBlock.openingAnalyzeFile();
        analyzeFilePage.uploadWavFile();
        analyzeFilePage.checkAnalyzeInformation();
    }

    @Description("Opening Research - Analyze File and upload long .wav file to analyze it")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void creatingAnalyzeFileLongWav() {
        Configuration.timeout = 40000;
        sidebarBlock.openingAnalyzeNow();
        sidebarBlock.openingAnalyzeFile();
        analyzeFilePage.uploadLongWavFile();
        analyzeFilePage.checkAnalyzeInformation();
    }

    @Description("Opening Research - Analyze File and upload .webm file to analyze it")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void creatingAnalyzeFileWebm() {
        Configuration.timeout = 40000;
        sidebarBlock.openingAnalyzeNow();
        sidebarBlock.openingAnalyzeFile();
        analyzeFilePage.uploadWebmFile();
        analyzeFilePage.checkAnalyzeInformation();
    }
}
