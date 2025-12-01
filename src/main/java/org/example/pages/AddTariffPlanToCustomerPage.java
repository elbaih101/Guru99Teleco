package org.example.pages;

import org.openqa.selenium.By;

public class AddTariffPlanToCustomerPage extends BasePage
{
    private static final By customerIdTextField = By.id("customer_id");
    private static final By submitButton = By.cssSelector("input[name='submit']");
    private static final By tariffPlan500RadioButton = By.cssSelector("label[for='sele']");
    private static final By header = By.cssSelector("section h2");

    public AddTariffPlanToCustomerPage()
    {
        super();
    }

    public AddTariffPlanToCustomerPage enterCustomerId(String customerId)
    {
        driver.elementActions().sendKeys(customerIdTextField, customerId);
        return this;
    }

    public AddTariffPlanToCustomerPage clickSubmitButton()
    {
        driver.elementActions().click(submitButton);
        return this;
    }

    public AddTariffPlanToCustomerPage clickTariffPlan500RadioButton()
    {

        driver.elementActions().jsClick(tariffPlan500RadioButton);
        return this;
    }
    public void assertHeaderContains(String text)
    {
        driver.validationActions().assertContains(driver.elementActions().getVisibleText(header), text);
    }

}
