package org.testcases;

import org.pageobjects.HomePage;
import org.pageobjects.RegistrationPage;
import org.testbase.BaseClass;
import org.testng.annotations.Test;

public class TC01_RegistrationTest extends BaseClass {


     //Master is a final group which contains all tests
    @Test(groups = {"Regression","Master"}) //actual Test method, to implement this test, we have to take the help of Page object classes
    public void verify_registration()
    {
        logger.info("*** Starting TC01_RegistrationTest ***");
        try {

            HomePage homePage = new HomePage(driver);
            homePage.clickMyAccount();
            logger.info("Clicked on My Account link");
            homePage.clickRegister();
            logger.info("Clicked on Register link");

            RegistrationPage registrationPage = new RegistrationPage(driver);

            logger.info("Providing customer details...");
            registrationPage.setTextFirstName(randomString().toUpperCase());
            registrationPage.setTextLastName(randomString().toUpperCase());
            registrationPage.setTextEmail(randomString() + "@gmail.com"); //randomly generated the email
            registrationPage.setTextTelephone(randomNumber());

            String password = randomeAlphanumeric();
            registrationPage.setTextPassword(password);
            registrationPage.setTextConfirmPassword(password);
            registrationPage.clickTextAgree();
            registrationPage.clickBtnContinue();
        } catch (Exception e) {
            logger.error("Test failed...");
            logger.debug("Debug logs...");
        }
        logger.info("*** Finished TC01_RegistrationTest ***");


    }

}


