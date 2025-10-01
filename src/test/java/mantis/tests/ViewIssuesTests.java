package mantis.tests;

import mantis.pages.MantisSite;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ViewIssuesTests extends BaseTest {
    private MantisSite mantisSite;

    @Test
    public void issuesNumberTest() throws InterruptedException {
        mantisSite = new MantisSite(driver);
        mantisSite.login("admin", "admin20");
        mantisSite.getMainPage().goToViewIssuesPage();

        mantisSite.getViewIssuesPage().resetFilter();

        // delete later (23-25)
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30),Duration.ofMillis(500));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@class='footer-content']")));

        mantisSite.getViewIssuesPage().scrollToTheBottom();

        int actualIssuesNumber = mantisSite.getViewIssuesPage().getNumberIssues();
        Assertions.assertEquals(50, actualIssuesNumber);

        System.out.println("Number of Issues in the 'Viewing Issues' table is = " + actualIssuesNumber);
    }
}
