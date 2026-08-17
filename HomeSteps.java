//package com.cheq.sauce_demo.stepdefinitions;
//
//import com.cheq.sauce_demo.hooks.Hooks;
//import com.cheq.sauce_demo.pages.BooksPage;
//import com.cheq.sauce_demo.pages.LoginPage;
//import io.cucumber.java.en.*;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//
//import static com.cheq.sauce_demo.hooks.Hooks.driver;
//
//public class HomeSteps {
//
//    WebDriver driver = Hooks.driver; //Do not delete this line
//
//    LoginPage loginPage;
//
//    public HomeSteps(){
//        this.loginPage = new LoginPage(driver);
//    }
//
//    @And("user clicks login button")
//    public void user_clicks_login_button(){
//        boolean isVisibleLoggedIn = driver.findElement(By.xpath("//a[@class='ico-logout']")).isDisplayed();
//        if (isVisibleLoggedIn) {
//            System.out.println("Successfully Logged In.");
//        } else {
//            System.out.println("Unsuccessful Logged In.");
//        }
//
//        String actualText = driver.findElement(By.xpath("//a[@class='ico-logout']")).getText();
//        String expectedText = "Log out";
//        System.out.println(actualText);
//
//        if (actualText.equals(expectedText)) {
//            System.out.println("Test is Passed");
//        } else {
//            System.out.println("Test is Failed");
//        }
//    }
//}
