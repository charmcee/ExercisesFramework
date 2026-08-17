package com.cheq.sauce_demo.stepdefinitions;

import com.cheq.sauce_demo.hooks.Hooks;
import com.cheq.sauce_demo.pages.BooksPage;
import com.cheq.sauce_demo.pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

public class BooksSteps {

    WebDriver driver = Hooks.driver; //Do not delete this line

    private LoginPage loginPage;
    BooksPage booksPage;

    public BooksSteps(){
        this.loginPage = new LoginPage(driver);
        this.booksPage = new BooksPage(driver);
    }

    // Steps 1-4 (Calls Login Page)
//    @Given("user should be in the Login page")
//    public void user_should_be_in_the_login_page () {
//        loginPage.clickLoginLink();
//    }
//    @When("user enters valid Email")
//    public void user_enters_valid_Email () {
//        loginPage.enterEmail("charmtest@email.com");
//    }
//    @And("user enters valid password")
//    public void user_enters_valid_Password () {
//        loginPage.enterPassword("sample@dm1n");
//    }
//    @And("user clicks login button")
//    public void user_clicks_login_button () {
//        loginPage.clickLoginBtn();
//    }

    // Steps 5-9 (Product Selection Steps)
    @When("user should click on the Books link")
    public void user_should_click_on_the_Books_link() {
        booksPage.clickBooksLink();
    }
    @And("user locates and clicks on the Fiction Book link")
    public void user_locates_and_clicks_on_the_Fiction_Book_link() {
        booksPage.clickFictionLink();
    }
    @Then("the product details page should open")
    public void the_product_details_page_should_open() {
        booksPage.verifyProductDetails();
    }
    @And("the price of the book should be visible")
    public void the_price_of_the_book_should_be_visible() {
        booksPage.verifyBookPrice();
    }
    @When("user clicks on the Add to cart button")
    public void user_clicks_on_the_Add_to_cart_button() {
        booksPage.clickAddToCartButton();
    }
    @Then("the book should be added to the cart")
    public void the_book_should_be_added_to_the_cart() {
        booksPage.clickAddToCartButton();
    }

    // Steps 10-12 (Cart Management Steps)
    @When("user clicks on the Shopping cart link")
    public void user_clicks_on_the_Shopping_cart_link() {
        booksPage.clickShoppingCartLink();
    }
    @Then("the cart page should display the added product")
    public void the_cart_page_should_display_the_added_product() {
        booksPage.verifyCartPage();
    }
    @When("user locate the Remove checkbox and should be available")
    public void user_locate_the_Remove_checkbox_and_is_available() {
        booksPage.verifyRemoveCheckbox();
    }
    @And("user clicks the Remove checkbox")
    public void user_clicks_the_Remove_checkbox() {
        booksPage.clickRemoveCheckbox();
    }
    @And("user clicks on the update shopping cart button")
    public void user_clicks_on_the_update_shopping_cart_button() {
        booksPage.clickUpdateCart();
    }
    @Then("the product should be removed from the cart")
    public void the_product_should_be_removed_from_the_cart() {
        booksPage.verifyUpdateCart();
    }

//    // Step 13 (Logout)
//    @And("user clicks on the Log out link")
//    public void user_clicks_on_the_Log_out_link () {
//        loginPage.clickLogOutLink();
//    }
//    @Then("user should be logged out successfully")
//    public void user_should_be_logged_out_successfully () {
//        loginPage.verifyLoginLink();
//    }
}