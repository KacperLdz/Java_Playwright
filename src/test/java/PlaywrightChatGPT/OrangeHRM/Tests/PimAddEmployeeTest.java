package PlaywrightChatGPT.OrangeHRM.Tests;

import PlaywrightChatGPT.BaseTest.BaseTest;
import PlaywrightChatGPT.OrangeHRM.Pages.*;
import org.junit.jupiter.api.Test;

public class PimAddEmployeeTest extends BaseTest {

    @Test
    void shouldAddEmployee() {

        LoginPage loginPage = new LoginPage(page);

        loginPage.navigate();
        loginPage.login("Admin", "admin123");

        DashboardPage dashboardPage = new DashboardPage(page);
        dashboardPage.openPimPage();


        PimPage pimPage = new PimPage(page);
        pimPage.openAddEmployeeForm();

        AddEmployeePage addEmployeePage = new AddEmployeePage(page);
        addEmployeePage.fillAddEmployeeForm("Jan", "Maria", "Nowak");
        addEmployeePage.clickSaveButton();

        PersonalDetailsPage personalDetailsPage = new PersonalDetailsPage(page);
        personalDetailsPage.employeeShouldBeAdded();



    }
}
