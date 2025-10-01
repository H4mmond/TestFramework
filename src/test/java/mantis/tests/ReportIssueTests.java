package mantis.tests;

import mantis.pages.MantisSite;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ReportIssueTests extends BaseTest{
    private MantisSite mantisSite;

    @Test
    public void createAndDeleteIssueTest() throws InterruptedException {
        mantisSite = new MantisSite(driver);
        SoftAssertions softAssert = new SoftAssertions();
        mantisSite.login("admin", "admin20");

        Thread.sleep(1000);
        softAssert.assertThat(driver.getCurrentUrl()).isEqualTo(mantisSite.getMainPage().expectedPageURL());
        softAssert.assertThat(mantisSite.getMainPage().isSidebarButtonSelected()).isTrue();
        softAssert.assertAll();

//        Assertions.assertEquals(mantisSite.getMainPage().expectedPageURL(), driver.getCurrentUrl(),
//                "The expected url and actual are not equal");
//        Assertions.assertTrue(mantisSite.getMainPage().isSidebarButtonSelected(),
//                "The sidebar button is not selected");

        mantisSite.getMainPage().goToReportIssue();

        Thread.sleep(1000);
        softAssert.assertThat(driver.getCurrentUrl()).isEqualTo(mantisSite.getReportIssuePage().expectedPageURL());
        softAssert.assertThat(mantisSite.getReportIssuePage().isSidebarButtonSelected()).isTrue();
        softAssert.assertAll();

//        Assertions.assertEquals(mantisSite.getReportIssuePage().expectedPageURL(), driver.getCurrentUrl(),
//                "The expected url and actual are not equal");
//        Assertions.assertTrue(mantisSite.getReportIssuePage().isSidebarButtonSelected(),
//                "The sidebar button is not selected");

        String issueSummary = mantisSite.getReportIssuePage().generateSummary();
        String issueDescription = mantisSite.getReportIssuePage().generateDescription();

        mantisSite.getReportIssuePage().enterRequiredFields(issueSummary, issueDescription);
        mantisSite.getReportIssuePage().submitIssue();

        Thread.sleep(1000);
        softAssert.assertThat(driver.getCurrentUrl()).isEqualTo(mantisSite.getSubmitIssuePage().expectedPageURL());
        softAssert.assertThat(mantisSite.getSubmitIssuePage().isOperationAlertSuccess()).isTrue();
        softAssert.assertAll();

//        Assertions.assertEquals(mantisSite.getSubmitIssuePage().expectedPageURL(), driver.getCurrentUrl(),
//                "The expected url and actual are not equal");
//        Assertions.assertTrue(mantisSite.getSubmitIssuePage().isOperationAlertSuccess(),
//                "The actual alert message does not contain the expected text");

        String shortIssueId = mantisSite.getSubmitIssuePage().getShortIssueId();

        Thread.sleep(2000);
        softAssert.assertThat(driver.getCurrentUrl()).isEqualTo(mantisSite.getViewIssuesPage().expectedPageURL());
        softAssert.assertThat(mantisSite.getViewIssuesPage().isSidebarButtonSelected()).isTrue();
        softAssert.assertAll();

//        Assertions.assertEquals(mantisSite.getViewIssuesPage().expectedPageURL(), driver.getCurrentUrl(),
//                "The expected url and actual are not equal");
//        Assertions.assertTrue(mantisSite.getViewIssuesPage().isSidebarButtonSelected(),
//                "The sidebar button is not selected");

        mantisSite.getViewIssuesPage().resetFilter();

        String fullIssueId = mantisSite.getViewIssuesPage().getFirstIssueId();

        Assertions.assertTrue(fullIssueId.contains(shortIssueId),
                "The actual first issue id does not contain the expected text");
        Assertions.assertEquals(issueSummary, mantisSite.getViewIssuesPage().getFirstIssueSummary(),
                "The expected first issue summary and actual are not equal");

        mantisSite.getViewIssuesPage().goToFirstIssuePage();

        Thread.sleep(1000);
        softAssert.assertThat(driver.getCurrentUrl()).isEqualTo(mantisSite.getIssuePage().expectedPageURL(shortIssueId));
        softAssert.assertAll();

//        Assertions.assertEquals(mantisSite.getIssuePage().expectedPageURL(shortIssueId), driver.getCurrentUrl(),
//                "The expected url and actual are not equal");

        String detailedSummary = mantisSite.getIssuePage().createSummaryKit(fullIssueId, issueSummary);

        Assertions.assertEquals(fullIssueId, mantisSite.getIssuePage().getIssueId(),
                "The expected issue id and actual are not equal");
        Assertions.assertEquals(detailedSummary, mantisSite.getIssuePage().getIssueSummary(),
                "The expected issue summary and actual are not equal");
        Assertions.assertEquals(issueDescription, mantisSite.getIssuePage().getIssueDescription(),
                "The expected issue description and actual are not equal");

        mantisSite.getIssuePage().goToIssueDeletePage();

        Thread.sleep(1000);
        softAssert.assertThat(driver.getCurrentUrl()).isEqualTo(mantisSite.getDeleteIssuePage().expectedPageURL());
        softAssert.assertAll();

//        Assertions.assertEquals(mantisSite.getDeleteIssuePage().expectedPageURL(), driver.getCurrentUrl(),
//                "The expected url and actual are not equal");
        Assertions.assertEquals(fullIssueId, mantisSite.getDeleteIssuePage().getSelectedIssueId(),
                "The expected issue id and actual are not equal");

        mantisSite.getDeleteIssuePage().deleteIssues();
        mantisSite.getViewIssuesPage().resetFilter();

        Assertions.assertNotEquals(fullIssueId, mantisSite.getViewIssuesPage().getFirstIssueId(),
                "The expected issue id and actual must be not equal");

        mantisSite.logout();
        Thread.sleep(1000);
        softAssert.assertThat(driver.getCurrentUrl()).isEqualTo(mantisSite.getPasswordPage().expectedPageURL());
        softAssert.assertAll();

//        Assertions.assertEquals(mantisSite.getPasswordPage().expectedPageURL(), driver.getCurrentUrl(),
//                "The expected url and actual are not equal");
    }
}
