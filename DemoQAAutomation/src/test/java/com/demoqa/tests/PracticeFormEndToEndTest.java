package com.demoqa.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class PracticeFormEndToEndTest extends BaseTest {

    @Test
    public void completeRegistrationFlow() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Step 1: Open the registration form
        driver.get("https://demoqa.com/automation-practice-form");

        // Step 2: Enter personal details
        driver.findElement(By.id("firstName")).sendKeys("Shekhar");
        driver.findElement(By.id("lastName")).sendKeys("Luhar");
        driver.findElement(By.id("userEmail")).sendKeys("shekhar@gmail.com");
        driver.findElement(By.cssSelector("label[for='gender-radio-1']")).click();
        driver.findElement(By.id("userNumber")).sendKeys("9876543210");

        // Step 3: Select checkbox and enter address
        driver.findElement(By.cssSelector("label[for='hobbies-checkbox-1']")).click();
        driver.findElement(By.id("currentAddress")).sendKeys("Mumbai");

        // Step 4: Submit the form
        driver.findElement(By.id("submit")).click();

        // Step 5: Verify confirmation
        WebElement popup = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.className("modal-content"))
        );
        String result = popup.getText();
        Assert.assertTrue(result.contains("Thanks for submitting the form"), "No confirmation");
        Assert.assertTrue(result.contains("Rahul Sharma"), "Name not displayed");
        System.out.println("Registration completed");
    }
}
