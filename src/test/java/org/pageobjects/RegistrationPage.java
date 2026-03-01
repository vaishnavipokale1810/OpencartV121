package org.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage  extends BasePage {

    public RegistrationPage(WebDriver driver){
        super(driver);
    }
    @FindBy(xpath = ("//input[@id='input-firstname']"))
    WebElement textFirstName;

    @FindBy(xpath =("//input[@id='input-lastname']"))
    WebElement textLastName;

    @FindBy(xpath =("//input[@id='input-email']"))
    WebElement textEmail;

    @FindBy(xpath = ("//input[@id='input-telephone']"))
    WebElement textTelephone;

    @FindBy(xpath = ("//input[@id= 'input-password']"))
    WebElement textPassword;

    @FindBy(xpath = ("//input[@id= 'input-confirm']"))
    WebElement textConfirmPassword;

    @FindBy(xpath = ("//input[@name='agree']"))
    WebElement textAgree;

    @FindBy(xpath =("//input[@value ='Continue']"))
    WebElement btnContinue;

    public void setTextFirstName(String firstName) {
        textFirstName.sendKeys(firstName);
    }

    public void setTextLastName(String lastName) {
        textLastName.sendKeys(lastName);
    }

    public void setTextEmail(String email) {
        textEmail.sendKeys(email);
    }

    public void setTextTelephone(String telephone) {
        textTelephone.sendKeys(telephone);
    }

    public void setTextPassword(String password) {
        textPassword.sendKeys(password);

    }

    public void setTextConfirmPassword(String confirmPassword) {
        textConfirmPassword.sendKeys(confirmPassword);
    }

    public void clickTextAgree() {
        textAgree.click();

    }

    public void clickBtnContinue() {
       btnContinue.click();
    }
}
