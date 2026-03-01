package org.pageobjects;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{


    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//input[@id ='input-email']")
    WebElement textEmailaddress;

    @FindBy(xpath = "//input[@id ='input-password']")
    WebElement textPassword;

    @FindBy(xpath = "//input[@value ='Login']")
    WebElement btnLogin;

    public void setTextEmailaddress(String emailaddress) {
        textEmailaddress.sendKeys(emailaddress);
    }

    public void setTextPassword(String password) {
        textPassword.sendKeys(password);

    }

    public void clickLogin() {
        btnLogin.click();
    }
}
