package mantis.pages;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SubmitIssuePage extends BasePage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//*[contains(@class,'alert')]//p[contains(@class,'bold')]")
    private WebElement operationAlertTitle;

    @FindBy(xpath = "//*[contains(text(),'View Submitted Issue')]")
    private WebElement viewSubmittedIssueButton;

    public SubmitIssuePage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(30), Duration.ofMillis(500));
//        PageFactory.initElements(driver, this);
    }

    public String expectedPageURL() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(@class,'alert')]")));
        return baseURL + "bug_report.php?posted=1";
    }

    public String getShortIssueId() {
        String[] messageArray = getViewSubmittedIssueButtonName().split("\\s+");
        return messageArray[messageArray.length - 1];
    }

    public String getOperationAlertName() {
        return operationAlertTitle.getText();
    }

    public String getViewSubmittedIssueButtonName() {
        return viewSubmittedIssueButton.getText();
    }

    public boolean isOperationAlertSuccess() {
        return getOperationAlertName().contains("Operation successful");
    }
}
