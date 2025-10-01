package mantis.pages;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.sql.Timestamp;
import java.time.Duration;

public class ReportIssuePage extends BasePage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//*[@id='sidebar']//li[.//*[normalize-space()='Report Issue']]")
    private WebElement reportIssuePageButton;

    @FindBy(css = "#summary")
    private WebElement fieldSummary;

    @FindBy(css = "#description")
    private WebElement fieldDescription;

    @FindBy(css = "input[value='Submit Issue']")
    private WebElement submitIssueButton;

    public ReportIssuePage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(30), Duration.ofMillis(500));
//        PageFactory.initElements(driver, this);
    }

    public String expectedPageURL() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='report_bug_form']")));
        return baseURL + "bug_report_page.php";
    }

    public boolean isSidebarButtonSelected() {
        String btnClasses = reportIssuePageButton.getAttribute("class");
        if (btnClasses != null) {
            return btnClasses.contains("active");
        } else {
            return false;
        }
    }

    public String generateSummary() {
        Timestamp timestamp = new Timestamp(System.currentTimeMillis());
        return "Test Summary " + timestamp;
    }

    public String generateDescription() {
        double randomValue = (double) (Math.random() * 100) + 0;
        return "Test Descriprion " + randomValue;
    }

    public void enterRequiredFields(String summary, String description) {
        fieldSummary.sendKeys(summary);
        fieldDescription.sendKeys(description);
    }

    public void submitIssue() {
        submitIssueButton.click();
    }
}
