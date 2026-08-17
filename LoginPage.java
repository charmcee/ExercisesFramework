package com.cheq.sauce_demo.pages;

import com.cheq.sauce_demo.utils.ElementUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;
    private ElementUtils element;

    private By LOGIN_HEADER = By.xpath("//a[@class='ico-login']");
    private By EMAIL_TXT = By.id("Email");
    private By PASSWORD_TXT = By.id("Password");
    private By LOGIN_BTN = By.xpath("//input[@value='Log in']");
    private By LOGOUT_LNK = By.xpath("//a[@class='ico-logout']");

    public LoginPage(WebDriver driver){
        this.driver = driver;
        this.element = new ElementUtils(driver);
    }
    public void clickLoginLink() {
        element.click(LOGIN_HEADER);
    }
    public void enterEmail(String email) {
        element.input(EMAIL_TXT, email);
    }
    public void enterPassword(String password) {
        element.input(PASSWORD_TXT, password);
    }
    public void clickLoginBtn() {
        element.click(LOGIN_BTN);
    }
    public void clickLogOutLink() {
        element.click(LOGOUT_LNK);
    }
    public void verifyLoginLink() {
        element.verifyDisplay(LOGIN_HEADER);
    }
}