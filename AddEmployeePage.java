package com.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddEmployeePage {
    private WebDriver driver; private WebDriverWait wait;
    private By firstName = By.name("firstName");
    private By lastName = By.name("lastName");
    private By save = By.xpath("//button[@type='submit']");

    public AddEmployeePage(WebDriver d, WebDriverWait w){ this.driver=d; this.wait=w; }

    public void addEmployee(String f, String l){
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).sendKeys(f);
        wait.until(ExpectedConditions.visibilityOfElementLocated(lastName)).sendKeys(l);
        wait.until(ExpectedConditions.elementToBeClickable(save)).click();
        // Optional: wait for Personal Details page as a success indicator
        // wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[normalize-space()='Personal Details']")));
    }
}
