package PlaywrightChatGPT.OrangeHRM.Tests;

import PlaywrightChatGPT.BaseTest.BaseTest;
import PlaywrightChatGPT.OrangeHRM.Pages.LoginPage;
import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.Test;

public class LoginPositiveTest extends BaseTest {
    @Test
    void shouldLoginSuccessfully() {

        LoginPage loginPage = new LoginPage(page);

        loginPage.navigate();
        loginPage.login("Admin", "admin123");

        PlaywrightAssertions.assertThat(page.getByRole(AriaRole.HEADING,
                new Page.GetByRoleOptions().setName("Dashboard"))).isVisible();

    }
}
