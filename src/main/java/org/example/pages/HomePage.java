package org.example.pages;

import org.openqa.selenium.By;

public class HomePage extends BasePage
{
    private static final By leftMenuIcon = By.cssSelector("nav.left a[href='#menu']");
    private static final By addCustomerMenuOption = By.cssSelector("#menu a[href='addcustomer.php']");
    private static final By addTariffPlanToCustomerMenuOption = By.cssSelector("nav a[href='assigntariffplantocustomer.php']");
    public HomePage() {
        super();
    }

   public HomePage clickLeftMenuIcon()
   {
       driver.elementActions().click(leftMenuIcon);
       return this;
   }

    public AddCustomerPage clickAddCustomerMenuOption()
    {
        driver.waitingActions().waitForElementTobeVisible(addCustomerMenuOption);
        driver.elementActions().click(addCustomerMenuOption);
        driver.waitingActions().waitForCurrentUrlToContain("addcustomer.php");
        return new AddCustomerPage();
    }
    public AddTariffPlanToCustomerPage clickAddTariffPlanToCustomerMenuOption()
    {
        driver.waitingActions().waitForElementTobeVisible(addTariffPlanToCustomerMenuOption);
        driver.elementActions().click(addTariffPlanToCustomerMenuOption);
        driver.waitingActions().waitForCurrentUrlToContain("assigntariffplantocustomer.php");
        return new AddTariffPlanToCustomerPage();
    }
}
