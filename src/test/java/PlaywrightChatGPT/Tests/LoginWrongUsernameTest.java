package PlaywrightChatGPT.Tests;

import PlaywrightChatGPT.BaseTest.BaseTest;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import PlaywrightChatGPT.Pages.LoginPage;
import org.junit.jupiter.api.Test;

public class LoginWrongUsernameTest extends BaseTest {
    @Test
    void invalidUserNameTest(){
        LoginPage loginPage = new LoginPage(page);

        loginPage.navigate();
        loginPage.login("incorrectUser", "Password123");

        PlaywrightAssertions.assertThat(page.locator("#error")).hasText("Your username is invalid!");
    }
}
