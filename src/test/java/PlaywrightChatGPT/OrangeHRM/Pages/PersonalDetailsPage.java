package PlaywrightChatGPT.OrangeHRM.Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class PersonalDetailsPage {
    private Page page;

    public PersonalDetailsPage(Page page) {
        this.page = page;
    }
    private Locator EmployeeFullName(){
        return page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Jan Nowak"));

    }
    public void employeeShouldBeAdded(){
        assertThat(EmployeeFullName()).isVisible();
    }
}
