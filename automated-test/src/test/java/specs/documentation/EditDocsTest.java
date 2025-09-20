package specs.documentation;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.Test;
import specs.BaseTest;

import static specs.BaseConstant.Documentation.*;

public class EditDocsTest extends BaseTest {

    @Description("Creating new documentation folder, creating new version of documentation, make active version and delete created folder")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void editDocumentation() {
        editDocsPage.openDocumentationEditDocs();
        editDocsPage.createNewFolder(
                MENU_TITLE,
                NAME,
                CODE,
                SEARCH_TAGS,
                TEXT_AREA_TEXT);
        editDocsPage.checkFolderIsCreated();
        editDocsPage.createDocumentationVersion(NAME);
        editDocsPage.checkDocumentVersions();
        editDocsPage.makeActiveVersion();
        editDocsPage.checkEditorMode();
        editDocsPage.deleteCreatedFolder();
    }

    @Description("Creating new documentation folder with empty Name and Code inputs; Body text area")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void creatingNewFolderWithEmptyFields() {
        editDocsPage.openDocumentationEditDocs();
        editDocsPage.createNewFolderWithEmptyFields();
        editDocsPage.checkWarningPopupWithEmptyBody(NAME, CODE);
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1070")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkEditButton() {
        editDocsPage.openDocumentation();
        editDocsPage.checkEditButton();
    }
}