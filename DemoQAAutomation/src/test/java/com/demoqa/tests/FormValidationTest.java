package com.demoqa.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class FormValidationTest extends BaseTest {

    @DataProvider(name = "emailData")
    public Object[][] getEmailData() {

        return new Object[][] {
            {"test@yahoo.com"}
        };
    }

    @Test(dataProvider = "emailData")
    public void validEmailTest(String email) {

        System.out.println("Testing email: " + email);

        driver.get("https://demoqa.com/text-box");

        driver.findElement(By.id("userEmail")).sendKeys(email);

        clickSubmit();

        String output = driver.findElement(
            By.id("output")
        ).getText();

        Assert.assertTrue(
            output.contains(email),
            "Valid email was not accepted"
        );
    }
}
