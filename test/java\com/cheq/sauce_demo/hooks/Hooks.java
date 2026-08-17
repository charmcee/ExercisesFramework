package com.cheq.sauce_demo.hooks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;

import java.time.Duration;

import static java.sql.DriverManager.getDriver;

public class Hooks {

    public static WebDriver driver;

    @Before
    public void setUp() {
        // Initialize WebDriver, e.g., ChromeDriver
        driver = new ChromeDriver();
        driver.manage().deleteAllCookies();
        driver.manage().window().maximize();
        driver.get("https://demowebshop.tricentis.com");
        System.out.println("Launching Browser");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
    }

    @After
    public void tearDown() throws InterruptedException {
        System.out.println("Closing Browser");
        if (driver != null) {
            try {
                // Pause execution for 60,000 milliseconds (1 minute)
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            driver.quit();
        }
    }
}

