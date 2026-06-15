package PlaywrightChatGPT.OrangeHRM.Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class AddEmployeePage {

    private final Page page;

    public AddEmployeePage(Page page) {
        this.page = page;

    }

    private Locator getFirstNameField() {
        return page.getByPlaceholder("First Name");
    }

    private Locator getLastMiddleNeameField() {
        return page.getByPlaceholder("Middle Name");
    }
    private Locator getLastNameField() {
        return page.getByPlaceholder("Last Name");
    }
    private Locator saveButon(){
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save"));
    }
    public void fillAddEmployeeForm(String firstName, String middleName, String lastName) {
        getFirstNameField().fill(firstName);
        getLastMiddleNeameField().fill(middleName);
        getLastNameField().fill(lastName);
    }
    public void clickSaveButton() {
        saveButon().click();
    }

}

