package org.testcases;

import org.pageobjects.HomePage;
import org.pageobjects.LoginPage;
import org.pageobjects.MyAccountPage;
import org.testbase.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;
import utilities.DataProviders;

public class TC03_LoginDDT extends BaseClass {
     //DataProviders is in another package/class so mentioned in method.If DataProvider is created in same class then its not required to mention
    @Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class, groups = "Datadriven")
    public void verify_loginDDT(String email,String pwd,String exp) throws InterruptedException {
        logger.info("***Starting TC03_LoginDDT***");


            try {
            //HomePage
            HomePage homePage = new HomePage(driver);
            homePage.clickMyAccount();
            homePage.clickLogin();

            //login
            LoginPage loginPage = new LoginPage(driver);
            loginPage.setTextEmailaddress(email);
            loginPage.setTextPassword(pwd);
            loginPage.clickLogin();

            //My Account
            MyAccountPage accountPage = new MyAccountPage(driver);
            boolean targetPage = accountPage.isMyAccountPageExists();

        /* Data is valid .> login success > test passed >logout
                            login failed > test fail

          Data is invalid .> login success > test fail >logout
                            login failed > test pass
                           */
            if (exp.equalsIgnoreCase("Valid")) { //if the data is valid
                if (targetPage == true) { //login is successful

                    accountPage.clickLogout();
                    //assertion should be after the action because after the assertion, no statement will be executed
                    Assert.assertTrue(true); //test is passed
                } //if target page==false then test will fail
                else {
                    Assert.assertTrue(false);
                }
            }
            if (exp.equalsIgnoreCase("Invalid")) {
                if (targetPage == true) { //login is successful

                    accountPage.clickLogout();
                    Assert.assertTrue(false);
                } else {
                    Assert.assertTrue(true);
                }
            }
            }catch (Exception e){
                Assert.fail();
            }
            Thread.sleep(3000);

            logger.info("***Finished TC03_LoginDDT***");

        }
    }