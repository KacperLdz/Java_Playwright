package PlaywrightChatGPT.OrangeHRM.Tests;

import PlaywrightChatGPT.BaseTest.BaseTest;
import PlaywrightChatGPT.OrangeHRM.Pages.LoginPage;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import org.junit.jupiter.api.Test;

public class LoginWrongPasswordTest extends BaseTest {

    @Test
    void shouldNotLoginWithWrongPassword() {

        LoginPage loginPage = new LoginPage(page);
        loginPage.navigate();
        loginPage.login("Admin", "WrongPassword");

        loginPage.verifyLoginUnsuccessful();
    }
}
