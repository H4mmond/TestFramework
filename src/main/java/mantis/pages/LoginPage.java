package mantis.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
    private final WebDriver driver;
//    private final WebDriverWait wait;

    @FindBy(css = "#username")
    private WebElement loginField;

    public LoginPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
//        wait = new WebDriverWait(driver, Duration.ofSeconds(30), Duration.ofMillis(500));
//        PageFactory.initElements(driver, this);
    }

    public void login(String login) {
        driver.get("https://academ-it.ru/mantisbt/login_page.php");

        if (driver.getCurrentUrl().equals("https://academ-it.ru/mantisbt/my_view_page.php")) {
            driver.findElement(By.xpath("//*[@class='dropdown-toggle']//*[@class='user-info']")).click();
            driver.findElement(By.xpath("//a[normalize-space()='Logout']")).click();
        }

        loginField.sendKeys(login);
        loginField.sendKeys(Keys.ENTER);
    }
}
