package com.example.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.List;

public class EmployeeListPage {
    private WebDriver driver; private WebDriverWait wait;

    // Table rows and 3rd column (Employee Name)
    private By rows = By.cssSelector("div.oxd-table-body div.oxd-table-card");
    private By nameCell = By.cssSelector("div.oxd-table-body div.oxd-table-card div.oxd-table-cell:nth-child(3)");
    private By nextBtn = By.xpath("//button[contains(@class,'oxd-pagination-page-item--previous-next')][last()]");

    public EmployeeListPage(WebDriver d, WebDriverWait w){ this.driver=d; this.wait=w; }

    public boolean isEmployeePresent(String fullName){
        while (true) {
            wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(rows));
            List<WebElement> names = driver.findElements(nameCell);
            for (WebElement n : names) {
                if (fullName.equalsIgnoreCase(n.getText().trim())) return true;
            }
            List<WebElement> nexts = driver.findElements(nextBtn);
            if (nexts.isEmpty() || nexts.get(0).getAttribute("disabled") != null) break;
            nexts.get(0).click();
        }
        return false;
    }
}
