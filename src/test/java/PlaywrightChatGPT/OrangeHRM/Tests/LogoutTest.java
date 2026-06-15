package PlaywrightChatGPT.OrangeHRM.Tests;

import PlaywrightChatGPT.BaseTest.BaseTest;
import PlaywrightChatGPT.OrangeHRM.Pages.DashboardPage;
import PlaywrightChatGPT.OrangeHRM.Pages.LoginPage;
import org.junit.jupiter.api.Test;

public class LogoutTest extends BaseTest {

    @Test
    void shouldLogoutSuccessfull() {

        LoginPage loginPage = new LoginPage(page);

        loginPage.navigate();

        DashboardPage dashboardPage =
                loginPage.login("Admin", "admin123");

        dashboardPage.shouldBeOpened();

        LoginPage afterLogout =
                dashboardPage.logout();

        afterLogout.shouldBeOnLoginPage();
    }
}