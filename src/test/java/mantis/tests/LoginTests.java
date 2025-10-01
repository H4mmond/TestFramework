package mantis.tests;

import mantis.pages.MantisSite;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class LoginTests extends BaseTest {
    private MantisSite mantisSite;

    @Test
    public void loginUrlTest() {
        String currentUrl = driver.getCurrentUrl();
        Assertions.assertEquals("https://academ-it.ru/mantisbt/login_page.php", currentUrl);
    }

    @Test
    public void loginTitleTest() {
        String currentTitle = driver.getTitle();
        Assertions.assertEquals("MantisBT", currentTitle);
    }

    @Test
    public void successfulLoginTest() {
        mantisSite = new MantisSite(driver);
        mantisSite.login("admin", "admin20");

        String actualUserName = mantisSite.getMainPage().getUserName();
        Assertions.assertEquals("admin", actualUserName);
    }

    @Test
    public void checkMainPageBlocksLoadingTest() {
        mantisSite = new MantisSite(driver);
        mantisSite.login("admin", "admin20");

        String title = mantisSite.getMainPage().getTitleAssignedToMeBlock();

        SoftAssertions softAssert = new SoftAssertions();

        softAssert.assertThat(mantisSite.getMainPage().isAssignedToMeBlockDisplayed()).isEqualTo(true);
        softAssert.assertThat(title).isEqualTo("Assigned to Me (Unresolved)");
        softAssert.assertThat(mantisSite.getMainPage().isUnassignedBlockDisplayed()).isEqualTo(true);

        softAssert.assertAll();
    }

    @Test
    public void negativeLoginTest() {
        mantisSite = new MantisSite(driver);
        mantisSite.login("admin", "someblabla");

        String actualErrorMessage = mantisSite.getPasswordPage().getErrorMessage();

        if (actualErrorMessage.contains("Your")) {
            Assertions.assertEquals("Your account may be disabled or blocked or the " +
                    "username/password you entered is incorrect.", actualErrorMessage);
        } else {
            Assertions.assertEquals("Возможно, ваша учетная запись заблокирована, " +
                    "или введенное регистрационное имя/пароль неправильны.", actualErrorMessage);
        }
    }
}
