package com.cheq.sauce_demo.stepdefinitions;

import com.cheq.sauce_demo.hooks.Hooks;
import com.cheq.sauce_demo.pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.datatable.DataTable;
import org.openqa.selenium.WebDriver;

import java.util.List;
import java.util.Map;

public class LoginSteps {

    WebDriver driver = Hooks.driver; //Do not delete this line
    LoginPage loginPage;

    public LoginSteps() {
        this.loginPage = new LoginPage(driver);
    }
    // Step 1
    @Given("user should be in the Login page")
    public void user_should_be_in_the_login_page () {
        loginPage.clickLoginLink();
    }
    // Step 2
    @When("user enters valid Email")
    public void user_enters_valid_Email(DataTable table){
        List<Map<String, String>> credentials = table.asMaps(String.class, String.class);
        String Email = credentials.get(0).get("Email").trim();
        if (Email.equalsIgnoreCase("<DYNAMIC>")) {
            Email = RegisterSteps.dynamicEmail;
        }
        loginPage.enterEmail(Email);
    }
    // Step 3
    @And("user enters valid password")
    public void user_enters_valid_Password (DataTable table) {
        List<Map<String, String>> credentials = table.asMaps(String.class, String.class);
        String password = credentials.get(0).get("password").trim();
        loginPage.enterPassword(password);
    }
    // Step 4
    @And("user clicks login button")
    public void user_clicks_login_button ()  {
        loginPage.clickLoginBtn();
    }
    // Step 5
    @And("user clicks on the Log out link")
    public void user_clicks_on_the_Log_out_link ()  {
        loginPage.clickLogOutLink();
    }
    // Step 6
    @Then("user should be logged out successfully")
    public void user_should_be_logged_out_successfully () {
        loginPage.verifyLoginLink();
    }
}
