package PlaywrightChatGPT.Tests;

import PlaywrightChatGPT.BaseTest.BaseTest;
import PlaywrightChatGPT.Pages.LoginPage;
import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import org.junit.jupiter.api.Test;

public class LoginPositiveTest  extends BaseTest{

   @Test
    void successfulLoginTest() {
       LoginPage loginPage = new LoginPage(page);

       loginPage.navigate();
       loginPage.login("student", "Password123");

       PlaywrightAssertions.assertThat(page)
               .hasURL("https://practicetestautomation.com/logged-in-successfully/");
   }
}