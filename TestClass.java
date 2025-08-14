package com.example.tests;

import org.testng.annotations.Test;
import org.testng.Assert;
import com.example.base.BaseClass;

public class TestClass extends BaseClass {

    @Test
    public void verifyLoginPageTitle() {
        // Optional pause to see page load before checking title
        demoPause();

        String actualTitle = driver.getTitle();
        System.out.println("Page Title: " + actualTitle);

        String expectedTitle = "OrangeHRM";
        Assert.assertEquals(actualTitle, expectedTitle, "Page title did not match!");

        // Pause again so the result stays visible
        demoPause();
    }

	private void demoPause() {
		// TODO Auto-generated method stub
		
	}
}
