package com.demoqa.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class PracticeFormEndToEndTest extends BaseTest {

    @Test
    public void completeRegistrationFlow() {

        WebDriverWait wait = new WebDriverWait(
            driver,
            Duration.ofSeconds(15)
        );

        // Step 1: Open the registration form
        driver.get("https://demoqa.com/automation-practice-form");

        Assert.assertTrue(
            driver.getCurrentUrl().contains(
                "automation-practice-form"
            )
        );

        System.out.println("Registration form opened");

        // Step 2: Enter student details
        driver.findElement(By.id("firstName")).sendKeys("Rahul");

        driver.findElement(By.id("lastName")).sendKeys("Sharma");

        driver.findElement(By.id("userEmail")).sendKeys("rahul@gmail.com");

        driver.findElement(
            By.cssSelector("label[for='gender-radio-1']")
        ).click();

        driver.findElement(By.id("userNumber")).sendKeys("9876543210");

        // Step 3: Enter subject
        driver.findElement(By.id("subjectsInput")).sendKeys("Eng");

        driver.findElement(By.id("subjectsInput")).sendKeys(Keys.ENTER);

        // Step 4: Select hobby and enter address
        driver.findElement(
            By.cssSelector("label[for='hobbies-checkbox-1']")
        ).click();

        driver.findElement(By.id("currentAddress")).sendKeys("Mumbai");

        System.out.println("Form filled");

        // Step 5: Submit the form
        clickSubmit();

        // Step 6: Wait for confirmation popup
        WebElement popup = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.className("modal-content")
            )
        );

        // Step 7: Verify confirmation
        String result = popup.getText();

        Assert.assertTrue(
            result.contains("Thanks for submitting the form"),
            "No confirmation"
        );

        Assert.assertTrue(
            result.contains("Rahul Sharma"),
            "Name not displayed"
        );

        Assert.assertTrue(
            result.contains("rahul@gmail.com"),
            "Email not displayed"
        );

        Assert.assertTrue(
            result.contains("9876543210"),
            "Mobile not displayed"
        );

        Assert.assertTrue(
            result.contains("English"),
            "Subject not displayed"
        );

        System.out.println("Registration completed");
    }
}