package com.example.tests;

import com.example.base.BaseClass;
import com.example.pages.*;
import org.testng.annotations.Test;

public class OrangeHRMWorkflowTests extends BaseClass {

    @Test
    public void addEmployeesFlow() {
        // 1. Login
        LoginPages login = new LoginPages(driver, wait);
        DashboardPage dash = login.login("Admin", "admin123");

        // 2. Navigate to PIM
        PIMPage pim = dash.goToPIM();

        // 3. Add employees
        String[][] employees = {
            {"John", "Doe"},
            {"Jane", "Smith"},
            {"Alex", "Brown"}
        };

        for (String[] emp : employees) {
            pim.addEmployee(emp[0], emp[1]);
        }

        // 4. Logout
        dash.logout();
    }
}
