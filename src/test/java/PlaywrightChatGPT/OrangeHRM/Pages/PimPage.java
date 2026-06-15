package PlaywrightChatGPT.OrangeHRM.Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class PimPage {

    private final Page page;

    public PimPage(Page page) {
        this.page = page;
    }

    private Locator employeeInformationHeading() {
        return page.getByRole(
                AriaRole.HEADING,
                new Page.GetByRoleOptions().setName("Employee Information")
        );
    }
    private Locator addEmployeeButton() {
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" Add"));
    }

    public void openAddEmployeeForm() {
        addEmployeeButton().click();
    }

    public void shouldBeOpened() {
        assertThat(employeeInformationHeading()).isVisible();
    }
}