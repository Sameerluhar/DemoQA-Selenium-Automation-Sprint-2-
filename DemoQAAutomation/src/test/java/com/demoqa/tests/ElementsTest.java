package com.demoqa.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ElementsTest extends BaseTest {

    @Test(priority = 1)
    public void selectRadioButton() {
        driver.get("https://demoqa.com/radio-button");
        driver.findElement(By.cssSelector("label[for='yesRadio']")).click();
        String result = driver.findElement(By.className("text-success")).getText();
        Assert.assertEquals(result, "Yes");
    }

    @Test(priority = 2)
    public void addWebTableRecord() {
        driver.get("https://demoqa.com/webtables");
        driver.findElement(By.id("addNewRecordButton")).click();
        driver.findElement(By.id("firstName")).sendKeys("Priya");
        driver.findElement(By.id("lastName")).sendKeys("Nair");
        driver.findElement(By.id("userEmail")).sendKeys("priya@gmail.com");
        driver.findElement(By.id("age")).sendKeys("28");
        driver.findElement(By.id("salary")).sendKeys("50000");
        driver.findElement(By.id("department")).sendKeys("Testing");
        driver.findElement(By.id("submit")).click();
        String page = driver.findElement(By.tagName("body")).getText();
        Assert.assertTrue(page.contains("priya@gmail.com"), "New record not found");
    }

    @Test(priority = 3)
    public void openModalDialog() {
        driver.get("https://demoqa.com/modal-dialogs");
        driver.findElement(By.id("showSmallModal")).click();
        String heading = driver.findElement(By.id("example-modal-sizes-title-sm")).getText();
        Assert.assertEquals(heading, "Small Modal");
    }
}
