package specs.documentation;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.Test;
import specs.BaseTest;

import static specs.BaseConstant.Documentation.CALL_CENTER_TEXT;
import static specs.BaseConstant.Documentation.SEARCH_TEXT;

public class DocumentationTest extends BaseTest {

    @Description("")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkDocumentationSearchAndEdit() {
        documentationPage.openDocumentation();
        documentationPage.searchingCallCenter(CALL_CENTER_TEXT);
        documentationPage.checkResultsOfSearching();
        documentationPage.editSearchedItem(CALL_CENTER_TEXT);
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1128 ; https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1141")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkSearchMatchesAndLinks() {
        documentationPage.openDocumentation();
        documentationPage.searchMatchesAndLinks(SEARCH_TEXT);
        documentationPage.checkMatchesAndLinksAndContent();
    }
}
