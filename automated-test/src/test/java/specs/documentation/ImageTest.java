package specs.documentation;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.Test;
import specs.BaseTest;

import static specs.BaseConstant.Documentation.HASHTAG_IMAGE;
import static specs.BaseConstant.Documentation.SECOND_HASHTAG_IMAGE;

public class ImageTest extends BaseTest {

    @Description("Uploading image, creating tags, replacing image and delete image")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void uploadingAndReplacingImage() {
        imagePage.openDocumentationImage();
        imagePage.uploadImage(HASHTAG_IMAGE);
        imagePage.checkUploadedImage();
        imagePage.addTagForImage(SECOND_HASHTAG_IMAGE);
        imagePage.replaceUploadedImage();
        imagePage.checkUploadedImage();
        imagePage.deleteUploadedImage();
    }

    @Description("Trying to add image without image and tag")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void creatingImageWithoutData() {
        imagePage.openDocumentationImage();
        imagePage.addImageWithEmptyFields();
        imagePage.checkDisplayedErrorText();
    }
}