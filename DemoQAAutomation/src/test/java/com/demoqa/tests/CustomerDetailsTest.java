package com.demoqa.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CustomerDetailsTest extends BaseTest {

    @Test(priority = 1)
    public void enterCustomerName() {

        driver.get("https://demoqa.com/text-box");

        WebElement name = driver.findElement(
            By.id("userName")
        );

        name.sendKeys("Rahul Sharma");

        Assert.assertEquals(
            name.getAttribute("value"),
            "Rahul Sharma"
        );

        System.out.println("Customer name entered");
    }

    @Test(priority = 2)
    public void submitCustomerDetails() {

        driver.get("https://demoqa.com/text-box");

        driver.findElement(By.id("userName")).sendKeys("Rahul Sharma");
        driver.findElement(By.id("userEmail")).sendKeys("rahul@gmail.com");
        driver.findElement(By.id("currentAddress")).sendKeys("Mumbai");
        driver.findElement(By.id("permanentAddress")).sendKeys("Pune");

        clickSubmit();

        String output = driver.findElement(
            By.id("output")
        ).getText();

        Assert.assertTrue(
            output.contains("Rahul Sharma"),
            "Name not displayed"
        );

        Assert.assertTrue(
            output.contains("rahul@gmail.com"),
            "Email not displayed"
        );

        Assert.assertTrue(
            output.contains("Mumbai"),
            "Current address not displayed"
        );

        Assert.assertTrue(
            output.contains("Pune"),
            "Permanent address not displayed"
        );

        System.out.println("Customer details submitted");
    }
}
