package PlaywrightChatGPT.Pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class LoginPage {

    private Page page;

    public LoginPage(Page page) {
        this.page = page;
    }

    public void navigate() {
        page.navigate("https://practicetestautomation.com/practice-test-login/");
    }

    public void login(String username, String password) {
        page.getByLabel("Username").fill(username);
        page.getByLabel("Password").fill(password);
        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Submit")).click();
    }

    // 🔥 NOWE METODY

    public boolean isLoginSuccessful() {
        return page.url().contains("logged-in-successfully");
    }

    public String getErrorMessage() {
        return page.locator("#error").textContent();
    }
}