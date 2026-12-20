package com.demoqa.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import java.time.Duration;

public class BaseTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
              .implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://demoqa.com/");

        System.out.println("DemoQA website opened");
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {

            driver.quit();

            System.out.println("Browser closed");
        }
    }

    public void clickSubmit() {

        WebElement submit = driver.findElement(
            By.id("submit")
        );

        Assert.assertTrue(
            submit.isDisplayed(),
            "Submit button is not displayed"
        );

        Assert.assertTrue(
            submit.isEnabled(),
            "Submit button is not enabled"
        );

        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].click();",
            submit
        );

        System.out.println("Submit button clicked");
    }
}
