package mantis.pages;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage extends BasePage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(xpath = "//span[@class='user-info']")
    private WebElement userName;

    @FindBy(xpath = "//*[@id='sidebar']//li[.//*[normalize-space()='My View']]")
    private WebElement myViewPageButton;

    @FindBy(xpath = "//*[@id='sidebar']//li[.//*[normalize-space()='View Issues']]")
    private WebElement viewIssuesPageButton;

    @FindBy(xpath = "//*[@id='sidebar']//li[.//*[normalize-space()='Report Issue']]")
    private WebElement reportIssuePageButton;

    @FindBy(xpath = "//*[@id='assigned']")
    private WebElement assignedToMeBlock;

    @FindBy(xpath = "//*[@id='unassigned']")
    private WebElement unassignedBlock;

    public MainPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(30), Duration.ofMillis(500));
//        PageFactory.initElements(driver, this);
    }

    public String expectedPageURL() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@class='navbar-brand']")));
        return baseURL + "my_view_page.php";
    }

    public boolean isSidebarButtonSelected() {
        String btnClasses = myViewPageButton.getAttribute("class");
        if (btnClasses != null) {
            return btnClasses.contains("active");
        } else {
            return false;
        }
    }

    public String getUserName() {
        return userName.getText();
    }

    public String getTitleAssignedToMeBlock() {
        return assignedToMeBlock.findElement(By.xpath("(//h4//a)[1]")).getText();
    }

    public boolean isAssignedToMeBlockDisplayed() {
        return assignedToMeBlock.isDisplayed();
    }

    public boolean isUnassignedBlockDisplayed() {
        return unassignedBlock.isDisplayed();
    }

    public void goToViewIssuesPage() {
        viewIssuesPageButton.click();
    }

    public void goToReportIssue() {
        reportIssuePageButton.click();
    }
}
