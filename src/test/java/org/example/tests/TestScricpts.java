package org.example.tests;

import org.example.drivers.DriverManager;
import org.example.drivers.GuiDriver;

import org.example.pages.HomePage;
import org.example.utils.listeners.TestNgListener;
import org.example.utils.properties.OnTheGoPropsManager;
import org.example.utils.properties.PropertiesUtil;

import org.testng.annotations.*;

import java.net.MalformedURLException;


@Listeners(TestNgListener.class)
public class TestScricpts
{

    @BeforeClass
    public void setup() throws MalformedURLException
    {
        PropertiesUtil props = new PropertiesUtil("src/main/resources/teleco.properties");
        DriverManager.initDriver("chrome");
        new GuiDriver(DriverManager.getDriver()).browserActions().navigateTo(props.getProperty("baseUrl"));
    }

    @Test(testName = "Add New Teleco Customer")
    public void addNewTelecoCustomer()
    {
        String customerId = new HomePage().clickLeftMenuIcon()
                .clickAddCustomerMenuOption()
                .clickBackGroundCheckDoneRadioButton()
                .enterFirstName("John")
                .enterLastName("Doe")
                .enterEmail("0V4Dk@example.com")
                .enterAddress("123 Main St")
                .enterMobileNumber("1234567890")
                .clickSubmitButton()
                .getCustomerId();
        OnTheGoPropsManager.setAndStore("captured_customer_id", customerId);
    }

    @Test(testName = "Add Tariff Plan to Customer")
    public void addTariffPlanToCustomer()
    {
        String customerId = OnTheGoPropsManager.get("captured_customer_id");
        new HomePage().clickLeftMenuIcon()
                .clickAddTariffPlanToCustomerMenuOption()
                .enterCustomerId(customerId)
                .clickSubmitButton()
                .clickTariffPlan500RadioButton()
                .clickSubmitButton()
                .assertHeaderContains("Congratulation Tariff Plan assigned");
    }

    @AfterClass
    public void tearDown()
    {
        DriverManager.quitDriver();
    }


}



