package com.example.tests;

import com.example.base.BaseClass;
import com.example.pages.LoginPages;
import org.testng.annotations.Test;

public class LoginTests extends BaseClass {

    @Test
    public void testValidLogin() {
        LoginPages loginPage = new LoginPages(driver, wait);
        loginPage.login("Admin", "admin123");
    }
}
