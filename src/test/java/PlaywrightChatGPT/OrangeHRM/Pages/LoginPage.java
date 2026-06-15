package PlaywrightChatGPT.OrangeHRM.Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginPage {

    private final Page page;

    public LoginPage(Page page) {
        this.page = page;
    }

    public void navigate() {
        page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    private Locator usernameInput() {
        return page.getByPlaceholder("Username");
    }

    private Locator passwordInput() {
        return page.getByPlaceholder("Password");
    }

    private Locator loginButton() {
        return page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Login")
        );
    }

    private Locator loginErrorMessage() {
        return page.getByText("Invalid credentials");
    }

    private Locator loginHeading() {
        return page.getByRole(
                AriaRole.HEADING,
                new Page.GetByRoleOptions().setName("Login")
        );
    }

    public DashboardPage login(String username, String password) {
        usernameInput().fill(username);
        passwordInput().fill(password);
        loginButton().click();

        return new DashboardPage(page);
    }

    public void verifyLoginUnsuccessful() {
        assertThat(loginErrorMessage()).isVisible();
    }

    public void shouldBeOnLoginPage() {
        assertThat(loginHeading()).isVisible();
    }
}