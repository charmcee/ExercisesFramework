package com.cheq.sauce_demo.stepdefinitions;

import com.cheq.sauce_demo.hooks.Hooks;
import com.cheq.sauce_demo.pages.RegisterPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.datatable.DataTable;
import org.openqa.selenium.WebDriver;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public class RegisterSteps {

    WebDriver driver = Hooks.driver; //Do not delete this line
    RegisterPage registerPage;

    public static String dynamicEmail = "NoriCee_" + UUID.randomUUID().toString().substring(0, 5) + "@email.com";

    public RegisterSteps() {
        this.registerPage = new RegisterPage(driver);
    }

    // Step 1
    @Given("User should be in Registration Page")
    public void user_should_be_in_registration_page() {
        registerPage.clickRegLink();
        registerPage.verifyRegBtn();
        }

    // Step 2
    @When("user selects valid gender")
    public void user_selects_valid_gender() {
        registerPage.selectGender();
    }

    // Step 3
    @And("user enters valid first name")
    public void user_enters_valid_first_name(DataTable table) {
        List<Map<String, String>> credentials = table.asMaps(String.class, String.class);
        String fname = credentials.get(0).get("fname").trim();
        registerPage.enterFName(fname);
    }

    // Step 4
    @And("user enters valid last name")
    public void user_enters_valid_last_name(DataTable table) {
        List<Map<String, String>> credentials = table.asMaps(String.class, String.class);
        String lname = credentials.get(0).get("lname").trim();
        registerPage.enterLName(lname);
    }

    // Step 5
    @And("user enters valid registration Email")
    public void user_enters_valid_registration_email(DataTable table) {
        List<Map<String, String>> credentials = table.asMaps(String.class, String.class);
        String Email = credentials.get(0).get("Email").trim();
        if (Email.equalsIgnoreCase("<DYNAMIC>")) {
            dynamicEmail = "NoriCee_" + System.currentTimeMillis() + "@email.com";
            Email = dynamicEmail;
        } else {
            dynamicEmail = Email;
        }
        registerPage.enterEmail(Email);
    }

    // Step 6
    @And("user enters valid Password")
    public void user_enters_valid_password(DataTable table) {
        List<Map<String, String>> credentials = table.asMaps(String.class, String.class);
        String password = credentials.get(0).get("password").trim();
        registerPage.enterPassword(password);
    }

    // Step 7
    @And("user enters valid Confirm Password")
    public void user_enters_valid_confirm_password(DataTable table) {
        List<Map<String, String>> credentials = table.asMaps(String.class, String.class);
        String cpassword = credentials.get(0).get("cpassword").trim();
        registerPage.enterCPassword(cpassword);
    }

    // Step 8
    @And("user clicks the register button")
    public void user_clicks_the_register_button() {
        registerPage.clickRegBtn();
    }

    // Step 9
    @Then("user should be registered successfully")
    public void user_should_be_registered_successfully() {
        registerPage.verifReg();
    }
}


