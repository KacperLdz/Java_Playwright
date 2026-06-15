package PlaywrightChatGPT.OrangeHRM.Tests;

import PlaywrightChatGPT.BaseTest.BaseTest;
import PlaywrightChatGPT.OrangeHRM.Pages.DashboardPage;
import PlaywrightChatGPT.OrangeHRM.Pages.LoginPage;
import PlaywrightChatGPT.OrangeHRM.Pages.PimPage;
import org.junit.jupiter.api.Test;

public class OpenPimTabTest extends BaseTest {

    @Test
    void shouldOpenPimTab() {

        LoginPage loginPage = new LoginPage(page);

        loginPage.navigate();

        DashboardPage dashboardPage =
                loginPage.login("Admin", "admin123");

        dashboardPage.shouldBeOpened();

        PimPage pimPage =
                dashboardPage.openPimPage();

        pimPage.shouldBeOpened();
    }
}