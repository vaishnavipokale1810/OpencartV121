package org.testcases;

import org.pageobjects.HomePage;
import org.pageobjects.LoginPage;
import org.pageobjects.MyAccountPage;
import org.testbase.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC02_LoginTest extends BaseClass {
    @Test(groups = {"Sanity","Master"})
    public void verify_login(){
        logger.info("**..Starting TC002_LoginTest..**");
        try {
            //HomePage
            HomePage homePage = new HomePage(driver);
            homePage.clickMyAccount();
            homePage.clickLogin();

            //login
            LoginPage loginPage = new LoginPage(driver);
            loginPage.setTextEmailaddress(p.getProperty("email"));
            loginPage.setTextPassword(p.getProperty("password"));
            loginPage.clickLogin();

            //My Account
            MyAccountPage accountPage = new MyAccountPage(driver);
            boolean targetPage = accountPage.isMyAccountPageExists();
            Assert.assertEquals(targetPage, true, "Login failed");
            //or Assert.assertTrue(targetPage);
        } catch (Exception e) {
            Assert.fail();
        }

        logger.info("\"**..Finished TC002_LoginTest..**\"");


    }
}
