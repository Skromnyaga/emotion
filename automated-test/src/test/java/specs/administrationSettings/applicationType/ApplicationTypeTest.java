package specs.administrationSettings.applicationType;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.Test;
import specs.BaseTest;

import static constants.applicationType.ApplicationTypeConstants.ApplicationTypeDropDowns.*;
import static constants.applicationType.ApplicationTypeConstants.ApplicationTypeFieldsData.*;
import static constants.applicationType.ApplicationTypeConstants.ApplicationTypeGroups.CONTACT_CENTERS_GROUP;
import static constants.applicationType.ApplicationTypeConstants.ApplicationTypeGroups.RISK_ASSESSMENT_GROUP;
import static constants.applicationType.ApplicationTypeConstants.ApplicationTypePermissionLevels.*;
import static constants.applicationType.ApplicationTypeConstants.ApplicationTypeStatuses.*;
import static constants.applicationType.ApplicationTypeConstants.ApplicationTypeTitles.*;
import static constants.applicationType.ApplicationTypeConstants.ApplicationTypes.*;
import static constants.applicationType.ApplicationTypeConstants.Deployments.*;
import static constants.createNewProject.CreateNewProjectConstants.ApplicationGroups.CALL_CENTERS_APP_GROUP;
import static constants.createNewProject.CreateNewProjectConstants.ApplicationGroups.RISK_ASSESSMENT_APP_GROUP;
import static constants.createNewProject.CreateNewProjectConstants.Applications.CALL_CENTER_STANDARD_APP;
import static constants.emotionalDiamond.EmotionalDiamondConstants.EmotionalDiamondAdvisors.ADVANCED_INSIGHT_EDIT_BUTTON;
import static constants.emotionalDiamond.EmotionalDiamondConstants.EmotionalDiamondEditPageElements.PLUGIN_DROP_DOWN;
import static constants.emotionalDiamond.EmotionalDiamondConstants.EmotionalDiamondEditPageElements.TEST_NAME_PLUGIN;
import static specs.BaseConstant.ProjectInformation.PROJECT_TITLE;
import static utils.CustomFramework.*;

public class ApplicationTypeTest extends BaseTest {

    @Description("")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void applicationTypeEdit() {
        sidebarBlock.openAdminTools();
        sidebarBlock.openApplicationsTypes();
        clickButton(CALL_CENTER_APPLICATION_TYPE);
        checkPageTitle(CALL_CENTER_APP_TYPE_TITLE);
        applicationTypePage.fillingApplicationTypeInputs(
                CALL_CENTER_NAME_DEFAULT,
                CALL_CENTER_PLUG_NAME,
                DOCKER_SERVICE_NAME,
                LICENSE_NUMBER,
                TEST_STT_PRICE);
        selectDropDownValue(PERMISSION_LEVEL_DROPDOWN, FIRST_PERMISSION_LEVEL);
        selectDropDownValue(STATUS_DROPDOWN, COMING_SOON_STATUS);
        selectDropDownValue(GROUPS_DROPDOWN, RISK_ASSESSMENT_GROUP);
        selectDropDownValue(CLOUD_CHARGE_TYPE_DROPDOWN, CHARGE_TYPE_CREDIT);
        selectDropDownValue(CLOUD_CHARGE_UNIT_DROPDOWN, CHARGE_UNIT_MINUTE_ROUNDED);
        selectDropDownValue(CLOUD_CREDIT_TYPE_DROPDOWN, CREDIT_TYPE_DOLLARS);
        selectDropDownValue(DOCKER_CHARGE_TYPE_DROPDOWN, DOCKER_CHARGE_TYPE_CREDIT);
        selectDropDownValue(DOCKER_CHARGE_UNIT_DROPDOWN, DOCKER_CHARGE_UNIT_TEST);
        selectDropDownValue(DOCKER_CREDIT_TYPE_DROPDOWN, DOCKER_CREDIT_TYPE_DAYS);
        applicationTypePage.fillingCloudInputs(CLOUD_PRICE_PER_UNIT);
        applicationTypePage.fillingDockerInputs(DOCKER_PRICE_PER_UNIT);
        applicationTypePage.fillDatasetsInputs(DIAMOND_EMOTIONS, RISK_EMOTION_PLAYER);
        saveChanges();
        sidebarBlock.openingDevelopmentTools();
        sidebarBlock.openingCreateNewProject();
        createNewProjectPage.createNewTestProjectWithTestAppType(
                PROJECT_TITLE,
                RISK_ASSESSMENT_APP_GROUP,
                CALL_CENTER_STANDARD_APP);
        createNewProjectPage.checksTestProjectStatusAndPricing();
        createNewProjectPage.checkDatasetsIsDisplayed();
        sidebarBlock.openAdminTools();
        sidebarBlock.openApplicationsTypes();
        clickButton(CALL_CENTER_APPLICATION_TYPE);
        checkPageTitle(CALL_CENTER_APP_TYPE_TITLE);
        applicationTypePage.fillingApplicationTypeInputs(
                CALL_CENTER_NAME_DEFAULT,
                CALL_CENTER_PLUG_NAME,
                DOCKER_SERVICE_NAME,
                CALL_CENTER_LICENSE_NUMBER,
                CALL_CENTER_STT_PRICE);
        selectDropDownValue(PERMISSION_LEVEL_DROPDOWN, ZERO_PERMISSION_LEVEL);
        selectDropDownValue(STATUS_DROPDOWN, PUBLISHED_STATUS);
        selectDropDownValue(GROUPS_DROPDOWN, RISK_ASSESSMENT_GROUP);
        selectDropDownValue(CLOUD_CHARGE_TYPE_DROPDOWN, CHARGE_TYPE_DAYS);
        selectDropDownValue(CLOUD_CHARGE_UNIT_DROPDOWN, CHARGE_UNIT_MINUTE_CUMULATIVE);
        selectDropDownValue(CLOUD_CREDIT_TYPE_DROPDOWN, CREDIT_TYPE_DAYS);
        selectDropDownValue(DOCKER_CHARGE_TYPE_DROPDOWN, DOCKER_CHARGE_TYPE_DAYS);
        selectDropDownValue(DOCKER_CHARGE_UNIT_DROPDOWN, DOCKER_CHARGE_UNIT_DAY);
        selectDropDownValue(DOCKER_CREDIT_TYPE_DROPDOWN, DOCKER_CREDIT_TYPE_DOLLARS);
        applicationTypePage.clearPricePerUnitInputs();
        applicationTypePage.clearDatasetInputs();
        saveChanges();
        sidebarBlock.openingDevelopmentTools();
        sidebarBlock.openingCreateNewProject();
        createNewProjectPage.createNewTestProjectWithTestAppType(
                PROJECT_TITLE,
                CALL_CENTERS_APP_GROUP,
                CALL_CENTER_STANDARD_APP);
        createNewProjectPage.checkDatasetsIsNotDisplayed();
    }

    @Description("")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void analyzeNowAppTypeEdit() {
        sidebarBlock.openAdminTools();
        sidebarBlock.openApplicationsTypes();
        clickButton(TEST_APPLICATION_TYPE);
        checkPageTitle(TEST_APP_TYPE_TITLE);
        applicationTypePage.fillingApplicationTypeInputs(
                TEST_NAME,
                PLUG_NAME,
                DOCKER_SERVICE_NAME,
                LICENSE_NUMBER,
                TEST_STT_PRICE);
        selectDropDownValue(PERMISSION_LEVEL_DROPDOWN, FIRST_PERMISSION_LEVEL);
        selectDropDownValue(STATUS_DROPDOWN, COMING_SOON_STATUS);
        selectDropDownValue(GROUPS_DROPDOWN, CONTACT_CENTERS_GROUP);
        selectDropDownValue(CLOUD_CHARGE_TYPE_DROPDOWN, CHARGE_TYPE_CREDIT);
        selectDropDownValue(CLOUD_CHARGE_UNIT_DROPDOWN, CHARGE_UNIT_MINUTE_ROUNDED);
        selectDropDownValue(CLOUD_CREDIT_TYPE_DROPDOWN, CREDIT_TYPE_DOLLARS);
        selectDropDownValue(DOCKER_CHARGE_TYPE_DROPDOWN, DOCKER_CHARGE_TYPE_CREDIT);
        selectDropDownValue(DOCKER_CHARGE_UNIT_DROPDOWN, DOCKER_CHARGE_UNIT_TEST);
        selectDropDownValue(DOCKER_CREDIT_TYPE_DROPDOWN, DOCKER_CREDIT_TYPE_DAYS);
        applicationTypePage.fillingCloudInputs(CLOUD_PRICE_PER_UNIT);
        applicationTypePage.fillingDockerInputs(DOCKER_PRICE_PER_UNIT);
        applicationTypePage.fillDatasetsInputs(DIAMOND_EMOTIONS, RISK_EMOTION_PLAYER);
        saveChanges();
        sidebarBlock.openingEmotionalDiamond();
        emotionalDiamondPage.editActivity(ADVANCED_INSIGHT_EDIT_BUTTON);
        selectDropDownValue(PLUGIN_DROP_DOWN, TEST_NAME_PLUGIN);
        sidebarBlock.openAdminTools();
        sidebarBlock.openApplicationsTypes();
        clickButton(TEST_NAME_APPLICATION_TYPE);
        checkPageTitle(TEST_NAME_APP_TYPE_TITLE);
        applicationTypePage.fillingApplicationTypeInputs(
                DEFAULT_NAME,
                PLUG_NAME,
                DOCKER_SERVICE_NAME,
                LICENSE_NUMBER,
                TEST_STT_PRICE);
        selectDropDownValue(PERMISSION_LEVEL_DROPDOWN, SECOND_PERMISSION_LEVEL);
        selectDropDownValue(STATUS_DROPDOWN, PRIVATE_STATUS);
        selectDropDownValue(GROUPS_DROPDOWN, RISK_ASSESSMENT_GROUP);
        selectDropDownValue(CLOUD_CHARGE_TYPE_DROPDOWN, CHARGE_TYPE_DAYS);
        selectDropDownValue(CLOUD_CHARGE_UNIT_DROPDOWN, CHARGE_UNIT_TEST);
        selectDropDownValue(CLOUD_CREDIT_TYPE_DROPDOWN, CREDIT_TYPE_DAYS);
        selectDropDownValue(DOCKER_CHARGE_TYPE_DROPDOWN, DOCKER_CHARGE_TYPE_DAYS);
        selectDropDownValue(DOCKER_CHARGE_UNIT_DROPDOWN, DOCKER_CHARGE_UNIT_MINUTE);
        selectDropDownValue(DOCKER_CREDIT_TYPE_DROPDOWN, DOCKER_CREDIT_TYPE_DOLLARS);
        applicationTypePage.clearPricePerUnitInputs();
        applicationTypePage.clearDatasetInputs();
        saveChanges();
    }
}