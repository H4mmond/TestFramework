package mantis.pages;

import mantis.utils.TestUtils;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ViewIssuesPage extends BasePage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//*[@id='sidebar']//li[.//*[normalize-space()='View Issues']]")
    private WebElement viewIssuesPageButton;

    @FindBy(xpath = "//*[@name='reset_query_button']")
    private WebElement btnResetFilter;

    @FindBy(xpath = "//*[@id='buglist']//tbody//tr[1]//*[@class='column-id']")
    private WebElement firstIssueId;

    @FindBy(xpath = "//*[@id='buglist']//tbody//tr[1]//*[@class='column-summary']")
    private WebElement firstIssueSummary;

    @FindBy(xpath = "//*[@id='buglist']//tbody//tr")
    private List<WebElement> issuesRows;

    @FindBy(xpath = "//*[@class='footer-content']")
    private WebElement footerBar;

    public ViewIssuesPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(30), Duration.ofMillis(500));
//        PageFactory.initElements(driver, this);
    }

    public String expectedPageURL() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='filter']")));
        return baseURL + "view_all_bug_page.php";
    }

    public boolean isSidebarButtonSelected() {
        String btnClasses = viewIssuesPageButton.getAttribute("class");
        if (btnClasses != null) {
            return btnClasses.contains("active");
        } else {
            return false;
        }
    }

    public String getFirstIssueId() {
        return firstIssueId.getText();
    }

    public String getFirstIssueSummary() {
        return firstIssueSummary.getText();
    }

    public int getNumberIssues() {
        return issuesRows.size();
    }

    public void resetFilter() throws InterruptedException {
        btnResetFilter.click();
        Thread.sleep(1500);
    }

    public void goToFirstIssuePage() {
        firstIssueId.click();
    }

    public void scrollToTheBottom() {
        TestUtils.scrollToElement(driver, footerBar);
    }
}
