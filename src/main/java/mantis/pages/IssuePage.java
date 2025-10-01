package mantis.pages;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class IssuePage extends BasePage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//*[@class='bug-header-data']//*[@class='bug-id']")
    private WebElement issueId;

    @FindBy(xpath = "//tbody//*[@class='bug-summary']")
    private WebElement issueSummary;

    @FindBy(xpath = "//tbody//*[@class='bug-description']")
    private WebElement issueDescription;

    @FindBy(xpath = "//input[@value='Delete']")
    private WebElement deleteIssueButton;

    public IssuePage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(30), Duration.ofMillis(500));
//        PageFactory.initElements(driver, this);
    }

    public String expectedPageURL(String shortId) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h4[text()='View Issue Details']")));
        return baseURL + "view.php?id=" + shortId;
    }

    public String createSummaryKit(String fullId, String summary) {
        return fullId + ": " + summary;
    }

    public String getIssueId() {
        return issueId.getText();
    }

    public String getIssueSummary() {
        return issueSummary.getText();
    }

    public String getIssueDescription() {
        return issueDescription.getText();
    }

    public void goToIssueDeletePage() {
        deleteIssueButton.click();
    }
}
