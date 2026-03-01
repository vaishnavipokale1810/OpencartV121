package org.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

//BasePage contains only Constructor
public class BasePage {

    WebDriver driver;
     public BasePage (WebDriver driver){
            this.driver = driver;
            PageFactory.initElements(driver,this);
     }
}
