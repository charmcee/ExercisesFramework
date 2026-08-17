package com.cheq.sauce_demo.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ElementUtils {
    private WebDriver driver;
    private WebDriverWait wait;

    public ElementUtils(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void input(By locator, String text){
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.sendKeys(text);
        System.out.println("Entered text in element: " + locator.toString() + " - Text: " + text);

    }

    public void click(By locator){
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        element.click();
        System.out.println("Clicked on element: " + locator.toString());

    }

    public void verifyDisplay(By locator){
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        boolean isVisible = element.isDisplayed();
        if (isVisible) {
            System.out.println("Element is displayed: " + locator.toString());
        } else {
            System.out.println("Element is not Visible: "+  locator.toString());

        }

    }

    public void getTextAndCompare(By locator, String expectedText) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        if (element.getText().equals(expectedText)) {
            System.out.println("Text matches expected: " + expectedText);
        } else {
            System.out.println("Text does not match expected. Found: " + element.getText() + ", Expected: " + expectedText);

        }

    }

}