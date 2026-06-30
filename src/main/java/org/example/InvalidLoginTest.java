package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class InvalidLoginTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.saucedemo.com");

        driver.findElement(By.id("user-name")).sendKeys("standard_user");

        driver.findElement(By.id("password")).sendKeys("wrongpassword");

        driver.findElement(By.id("login-button")).click();

        String errorMessage =
                driver.findElement(By.cssSelector("h3[data-test='error']")).getText();

        if(errorMessage.contains("Username and password do not match")) {
            System.out.println("Invalid Login Test Passed");
        } else {
            System.out.println("Invalid Login Test Failed");
        }

        driver.quit();
    }
}