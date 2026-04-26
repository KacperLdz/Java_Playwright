package PlaywrightChatGPT.OrangeHRM.Pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class DashboardPage {

    private Page page;

    public DashboardPage(Page page) {
        this.page = page;
    }

    // 🔹 logout
    public void logout() {
        page.locator(".oxd-userdropdown-name").click();

        page.getByRole(AriaRole.MENUITEM,
                new Page.GetByRoleOptions().setName("Logout")).click();
    }

    // 🔹 sprawdzenie czy jesteśmy na dashboardzie
    public boolean isDashboardVisible() {
        return page.getByRole(AriaRole.HEADING,
                new Page.GetByRoleOptions().setName("Dashboard")).isVisible();
    }

    // 🔹 sprawdzenie czy wróciliśmy do login page
    public boolean isLoginPageVisible() {
        return page.getByPlaceholder("Username").isVisible();
    }
}