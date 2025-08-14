package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HeaderBar {
    private WebDriver driver; private WebDriverWait wait;
    private By userMenu = By.cssSelector("p.oxd-userdropdown-name");
    private By logout = By.xpath("//a[normalize-space()='Logout']");

    public HeaderBar(WebDriver d, WebDriverWait w){ this.driver=d; this.wait=w; }

    public void logout(){
        wait.until(ExpectedConditions.elementToBeClickable(userMenu)).click();
        wait.until(ExpectedConditions.elementToBeClickable(logout)).click();
    }
}
