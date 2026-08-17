package com.cheq.sauce_demo.pages;

import com.cheq.sauce_demo.utils.ElementUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class BooksPage {
    private WebDriver driver;
    private ElementUtils element;

    // 1. Declare locator using allowed XPath syntax (ANCESTOR + CONTAINS)
    private By BOOKS_LINK = By.xpath("//a[contains(text(), 'Books')]");
    //SEARCH HOW TO ADD WebDriverWait
    private By FICTION_LINK = By.xpath("//a[contains(text(), 'Fiction')]/ancestor::h2[contains(@class, 'product-title')]/a");
    private By PROD_DET = By.xpath("//strong[@class='current-item']");
    private By BOOK_PRICE = By.xpath("//div[contains(@class, 'product-price')]/descendant::span");
    private By ADDTOCART_BTN = By.id("add-to-cart-button-45");
    private By ADDED_TOCART = By.xpath("//span[text()='Shopping cart']");
    private By SHPCRT_LINK = By.xpath("//span[text()='Shopping cart']");
    private By CART_PAGE = By.xpath("//tr[contains(@class, 'cart-item-row')]");
    private By REM_CBX = By.xpath("//span[contains(@class, 'td-title')]/following-sibling::input[contains(@name, 'removefromcart')]");
    private By REM_CLCK = By.xpath("//span[contains(@class, 'td-title')]/following-sibling::input[contains(@name, 'removefromcart')]");
    private By UPDCRT_BTN = By.xpath("//input[contains(@name, 'updatecart')]");
    private By EMPY_CRT = By.xpath("//div[contains(@class, 'order-summary-content') and contains(text(), 'Your Shopping Cart is empty!')]");

    public BooksPage(WebDriver driver) {
        this.driver = driver;
        this.element = new ElementUtils(driver);
    }

    public void clickBooksLink(){
        element.click(BOOKS_LINK);
    }
    public void clickFictionLink(){
        element.click(FICTION_LINK);
    }

    public void verifyProductDetails(){
       element.verifyDisplay(PROD_DET);
    }
    public void verifyBookPrice(){
       element.verifyDisplay(BOOK_PRICE);
    }
    public void clickAddToCartButton(){
        element.click(ADDTOCART_BTN);
    }
    public void verifyAddedToCart(){
        element.verifyDisplay(ADDED_TOCART);
    }
    public void clickShoppingCartLink(){
        element.click(SHPCRT_LINK);
    }
    public void verifyCartPage(){
        element.verifyDisplay(CART_PAGE);
    }
    public void verifyRemoveCheckbox(){
        element.verifyDisplay(REM_CBX);
    }
    public void clickRemoveCheckbox(){
        element.click(REM_CLCK);
    }
    public void clickUpdateCart(){
        element.click(UPDCRT_BTN);
    }
    public void verifyUpdateCart(){
        element.verifyDisplay(EMPY_CRT);
    }
}

