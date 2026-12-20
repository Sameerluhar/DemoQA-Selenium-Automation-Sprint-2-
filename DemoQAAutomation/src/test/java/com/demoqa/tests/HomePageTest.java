package com.demoqa.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test(priority = 1)
    public void verifyTitle() {

        String title = driver.getTitle();

        System.out.println("Page title: " + title);

        Assert.assertTrue(
            title.toLowerCase().contains("demo"),
            "Incorrect page title"
        );
    }

    @Test(priority = 2)
    public void verifyURL() {

        String url = driver.getCurrentUrl();

        Assert.assertTrue(
            url.contains("demoqa"),
            "Incorrect website URL"
        );

        System.out.println("URL verified");
    }

    @Test(priority = 3)
    public void verifyElementsSection() {

        boolean displayed = driver.findElement(
            By.xpath("//h5[contains(text(),'Elements')]")
        ).isDisplayed();

        Assert.assertTrue(
            displayed,
            "Elements section is not displayed"
        );

        System.out.println("Elements section verified");
    }
}
