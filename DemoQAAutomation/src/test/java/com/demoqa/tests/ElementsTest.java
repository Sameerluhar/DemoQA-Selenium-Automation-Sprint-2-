package com.demoqa.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

public class ElementsTest extends BaseTest {

    @Test(priority = 1)
    public void selectRadioButton() {

        driver.get("https://demoqa.com/radio-button");

        driver.findElement(
            By.cssSelector("label[for='yesRadio']")
        ).click();

        String result = driver.findElement(
            By.className("text-success")
        ).getText();

        Assert.assertEquals(
            result,
            "Yes"
        );

        System.out.println("Radio button selected");
    }

    @Test(priority = 2)
    public void addWebTableRecord() {

        WebDriverWait wait = new WebDriverWait(
            driver,
            Duration.ofSeconds(10)
        );

        driver.get("https://demoqa.com/webtables");

        driver.findElement(By.id("addNewRecordButton")).click();

        driver.findElement(By.id("firstName")).sendKeys("Priya");
        driver.findElement(By.id("lastName")).sendKeys("Nair");
        driver.findElement(By.id("userEmail")).sendKeys("priya@gmail.com");
        driver.findElement(By.id("age")).sendKeys("28");
        driver.findElement(By.id("salary")).sendKeys("50000");
        driver.findElement(By.id("department")).sendKeys("Testing");

        clickSubmit();

        wait.until(
            ExpectedConditions.invisibilityOfElementLocated(
                By.id("registration-form-modal")
            )
        );

        String page = driver.findElement(
            By.tagName("body")
        ).getText();

        Assert.assertTrue(
            page.contains("priya@gmail.com"),
            "New record not found"
        );

        System.out.println("Web table record added");
    }

    @Test(priority = 3)
    public void openModalDialog() {

        driver.get("https://demoqa.com/modal-dialogs");

        driver.findElement(By.id("showSmallModal")).click();

        String heading = driver.findElement(
            By.id("example-modal-sizes-title-sm")
        ).getText();

        Assert.assertEquals(
            heading,
            "Small Modal"
        );

        System.out.println("Modal dialog opened");
    }
}
