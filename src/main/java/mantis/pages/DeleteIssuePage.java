package mantis.pages;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DeleteIssuePage extends BasePage{
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//*[@id='action-group-div']//td//a")
    private WebElement selectedIssueId;

    @FindBy(xpath = "//input[@value='Delete Issues']")
    private WebElement deleteIssuesButton;

    public DeleteIssuePage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(30), Duration.ofMillis(500));
//        PageFactory.initElements(driver, this);
    }

    public String expectedPageURL() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='action-group-div']")));
        return baseURL + "bug_actiongroup_page.php";
    }

    public String getSelectedIssueId() {
        return selectedIssueId.getText();
    }

    public void deleteIssues() {
        deleteIssuesButton.click();
    }
}
