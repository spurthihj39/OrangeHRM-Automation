package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DashboardPage {

    WebDriver driver;
    WebDriverWait wait;

    private By pimMenu = By.xpath("//span[text()='PIM']");
    private By profileIcon = By.xpath("//span[@class='oxd-userdropdown-tab']");
    private By logoutButton = By.xpath("//a[text()='Logout']");

    public DashboardPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public PIMPage goToPIM() {
        wait.until(ExpectedConditions.elementToBeClickable(pimMenu)).click();
        return new PIMPage(driver, wait);
    }

    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(profileIcon)).click();
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
    }
}
