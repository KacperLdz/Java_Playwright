package PlaywrightChatGPT.Tests;

import PlaywrightChatGPT.BaseTest.BaseTest;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import PlaywrightChatGPT.Pages.LoginPage;
import org.junit.jupiter.api.Test;

public class LoginWrongPasswordTest extends BaseTest {

    @Test
    void invalidPasswordTest() {

        LoginPage loginPage = new LoginPage(page);

        loginPage.navigate();
        loginPage.login("student", "incorrectPassword");

        PlaywrightAssertions.assertThat(page.locator("#error"))
                .hasText("Your password is invalid!");
    }
}