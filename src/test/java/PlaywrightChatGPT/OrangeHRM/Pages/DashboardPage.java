package PlaywrightChatGPT.OrangeHRM.Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class DashboardPage {

    private final Page page;

    public DashboardPage(Page page) {
        this.page = page;
    }

    private Locator dashboardHeading() {
        return page.getByRole(
                AriaRole.HEADING,
                new Page.GetByRoleOptions().setName("Dashboard")
        );
    }

    private Locator pimMenu() {
        return page.getByRole(
                AriaRole.LINK,
                new Page.GetByRoleOptions().setName("PIM")
        );
    }

    private Locator userDropdown() {
        return page.locator(".oxd-userdropdown-name");
    }

    private Locator logoutButton() {
        return page.getByRole(
                AriaRole.MENUITEM,
                new Page.GetByRoleOptions().setName("Logout")
        );
    }

    public void shouldBeOpened() {
        assertThat(dashboardHeading()).isVisible();
    }

    public PimPage openPimPage() {
        pimMenu().click();
        return new PimPage(page);
    }

    public LoginPage logout() {
        userDropdown().click();
        logoutButton().click();

        return new LoginPage(page);
    }
}