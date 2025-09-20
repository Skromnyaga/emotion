package specs.administrationSettings.research;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import specs.BaseTest;

public class UploadFilesTest extends BaseTest {

    @Description("Ticket ND-979; https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-979")
    @Severity(SeverityLevel.NORMAL)
    @Disabled
    @Test
    public void uploadNewFile() {
        uploadFilesPage.openUploadFilesModule();
        uploadFilesPage.uploadWavFile();
        uploadFilesPage.deleteUploadedFile();
        uploadFilesPage.uploadingFileAfterDeleting();
        uploadFilesPage.deleteUploadedFile();
    }
}