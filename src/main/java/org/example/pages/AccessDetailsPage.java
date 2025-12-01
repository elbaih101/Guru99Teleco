package org.example.pages;

import org.openqa.selenium.By;

public class AccessDetailsPage extends BasePage
{
    private static final By customerId = By.cssSelector("td h3");

    public AccessDetailsPage() {
        super();
    }

    public String getCustomerId()
    {
        return driver.elementActions().getVisibleText(customerId);
    }
}
