package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SauceDemoLogin {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        // Open SauceDemo
        driver.get("https://www.saucedemo.com");

        // Login
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // Open menu
        driver.findElement(By.id("react-burger-menu-btn")).click();

        Thread.sleep(3000);

        // Logout
        driver.findElement(By.id("logout_sidebar_link")).click();

        Thread.sleep(3000);

        // Verify logout by checking login button is visible again
        boolean loginButtonDisplayed =
                driver.findElement(By.id("login-button")).isDisplayed();

        if (loginButtonDisplayed) {
            System.out.println("Logout Test Passed");
        } else {
            System.out.println("Logout Test Failed");
        }

        Thread.sleep(2000);

        driver.quit();
    }
}