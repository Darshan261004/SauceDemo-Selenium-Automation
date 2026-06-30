package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RemoveProductTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.saucedemo.com");

        driver.findElement(By.id("user-name")).sendKeys("standard_user");

        driver.findElement(By.id("password")).sendKeys("secret_sauce");

        driver.findElement(By.id("login-button")).click();

        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();

        driver.findElement(By.id("remove-sauce-labs-backpack")).click();

        String buttonText = driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).getText();

        if(buttonText.equals("Add to cart")) {
            System.out.println("Remove Product Test Passed");
        } else {
            System.out.println("Remove Product Test Failed");
        }

        driver.quit();
    }
}