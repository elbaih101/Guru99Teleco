package org.example.pages;

import org.openqa.selenium.By;

public class AddCustomerPage extends BasePage
{

    public AddCustomerPage()
    {
        super();
    }

    private static final By backGroundCheckDoneRadioButton = By.cssSelector("label[for='done']");
    private static final By firstNameTextField = By.id("fname");
    private static final By lastNameTextField = By.id("lname");
    private static final By emailTextField = By.id("email");
    private static final By addressTextArea = By.cssSelector("textarea[name='addr']");
    private static final By mobileNumberTextField = By.id("telephoneno");
    private static final By submitButton = By.cssSelector("input[name='submit']");

    public AddCustomerPage clickBackGroundCheckDoneRadioButton()
    {

        driver.elementActions().click(backGroundCheckDoneRadioButton);
        return this;
    }

    public AddCustomerPage enterFirstName(String firstName)
    {
        driver.elementActions().sendKeys(firstNameTextField, firstName);
        return this;
    }

    public AddCustomerPage enterLastName(String lastName)
    {
        driver.elementActions().sendKeys(lastNameTextField, lastName);
        return this;
    }

    public AddCustomerPage enterEmail(String email)
    {
        driver.elementActions().sendKeys(emailTextField, email);
        return this;
    }

    public AddCustomerPage enterAddress(String address)
    {
        driver.elementActions().sendKeys(addressTextArea, address);
        return this;
    }

    public AddCustomerPage enterMobileNumber(String mobileNumber)
    {
        driver.elementActions().sendKeys(mobileNumberTextField, mobileNumber);
        return this;
    }

    public AccessDetailsPage clickSubmitButton()
    {
        driver.elementActions().click(submitButton);
        return new AccessDetailsPage();
    }
}
