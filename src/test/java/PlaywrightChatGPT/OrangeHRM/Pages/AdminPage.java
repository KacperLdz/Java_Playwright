package PlaywrightChatGPT.OrangeHRM.Pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class AdminPage {
    private Page page;

    public AdminPage(Page page) {
        this.page = page;
    }

    public void openAdminTab(){
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Admin")).click();
    }
    //sprawdzanie czy jestemy na zakładce "Admin"
    public boolean isOnAdminTab(){
        return page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("System users")).isVisible();
    }
}
