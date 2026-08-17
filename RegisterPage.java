package com.cheq.sauce_demo.pages;

import com.cheq.sauce_demo.utils.ElementUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {
    private WebDriver driver;
    private ElementUtils element;

    private By REGISTER_HEADER = By.xpath("//a[@href='/register']");
    private By REGISTER_BTN = By.id("register-button");
    private By GENDER_RBTN = By.id("gender-female");
    private By FNAME_TXT = By.id("FirstName");
    private By LNAME_TXT = By.id("LastName");
    private By EMAIL_TXT = By.id("Email");
    private By PASSWORD_TXT = By.id("Password");
    private By CPASSWORD_TXT = By.id("ConfirmPassword");
    private By REGISTERED_TXT = By.xpath("//div[@class='result']");

    public RegisterPage(WebDriver driver){
        this.driver = driver;
        this.element = new ElementUtils(driver);
    }

    public void clickRegLink(){
        element.click(REGISTER_HEADER);
    }
    public void verifyRegBtn (){
        element.verifyDisplay(REGISTER_BTN);
    }
    public void selectGender(){
        element.click(GENDER_RBTN);
    }
    public void enterFName(String FName){
        element.input(FNAME_TXT, FName );
    }
    public void enterLName(String LName){
        element.input(LNAME_TXT, LName);
    }
    public void enterEmail(String Email){
        element.input(EMAIL_TXT, Email);
    }
    public void enterPassword(String password){
        element.input(PASSWORD_TXT, password);
    }
    public void enterCPassword(String cpassword){
        element.input(CPASSWORD_TXT, cpassword);
    }
    public void clickRegBtn(){
        element.click(REGISTER_BTN);
    }
    public void verifReg(){
        element.verifyDisplay(REGISTERED_TXT);
    }
}
