package mantis.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MantisSite {
    private final WebDriver driver;
    private LoginPage loginPage;
    private PasswordPage passwordPage;
    private MainPage mainPage;
    private ViewIssuesPage viewIssuesPage;
    private IssuePage issuePage;
    private DeleteIssuePage deleteIssuePage;
    private ReportIssuePage reportIssuePage;
    private SubmitIssuePage submitIssuePage;

    public MantisSite(WebDriver driver) {
        this.driver = driver;

        loginPage = new LoginPage(driver);
        passwordPage = new PasswordPage(driver);
        mainPage = new MainPage(driver);
        viewIssuesPage = new ViewIssuesPage(driver);
        issuePage = new IssuePage(driver);
        deleteIssuePage = new DeleteIssuePage(driver);
        reportIssuePage = new ReportIssuePage(driver);
        submitIssuePage = new SubmitIssuePage(driver);
    }

    public void login(String login, String password) {
        loginPage.login(login);
        passwordPage.login(password);
    }

    public void logout() {
        driver.findElement(By.xpath("//*[@class='dropdown-toggle']//*[@class='user-info']")).click();
        driver.findElement(By.xpath("//a[normalize-space()='Logout']")).click();
    }

    public LoginPage getLoginPage() {
        return loginPage;
    }

    public PasswordPage getPasswordPage() {
        return passwordPage;
    }

    public MainPage getMainPage() {
        return mainPage;
    }

    public ViewIssuesPage getViewIssuesPage() {
        return viewIssuesPage;
    }

    public IssuePage getIssuePage() {
        return issuePage;
    }

    public DeleteIssuePage getDeleteIssuePage() {
        return deleteIssuePage;
    }

    public ReportIssuePage getReportIssuePage() {
        return reportIssuePage;
    }

    public SubmitIssuePage getSubmitIssuePage() {
        return submitIssuePage;
    }
}
