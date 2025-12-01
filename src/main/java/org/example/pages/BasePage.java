package org.example.pages;

import org.example.drivers.DriverManager;
import org.example.drivers.GuiDriver;
import org.example.drivers.MobileDriver;

public class BasePage
{
    GuiDriver driver ;
    public BasePage (){
        this.driver=new GuiDriver(DriverManager.getDriver());
    }
}
