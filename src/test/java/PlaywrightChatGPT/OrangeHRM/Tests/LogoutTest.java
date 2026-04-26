package PlaywrightChatGPT.OrangeHRM.Tests;

import PlaywrightChatGPT.BaseTest.BaseTest;
import PlaywrightChatGPT.OrangeHRM.Pages.LoginPage;
import PlaywrightChatGPT.OrangeHRM.Pages.DashboardPage;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.Test;

public class LogoutTest extends BaseTest {

    @Test
    void shouldLogoutUser() {

        // 1. Login
        LoginPage loginPage = new LoginPage(page);
        loginPage.navigate();
        loginPage.login("Admin", "admin123");

        // 2. Verify login (dashboard)
        DashboardPage dashboardPage = new DashboardPage(page);
        PlaywrightAssertions.assertThat(page.getByRole(AriaRole.HEADING,
                new Page.GetByRoleOptions().setName("Dashboard"))).isVisible();

        // 3. Logout
        dashboardPage.logout();

        // 4. Verify logout (login page)
        PlaywrightAssertions.assertThat(page.getByPlaceholder("Username")).isVisible();
    }
}