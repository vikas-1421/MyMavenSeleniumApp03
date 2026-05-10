package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class App {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://automationexercise.com/");

        Thread.sleep(5000);

        // Click Signup/Login button
        driver.findElement(By.linkText("Signup / Login")).click();

        Thread.sleep(3000);

        // Enter email
        driver.findElement(By.name("email")).sendKeys("test@gmail.com");

        Thread.sleep(2000);

        // Enter password
        driver.findElement(By.name("password")).sendKeys("test123");

        Thread.sleep(2000);

        // Click login button
        driver.findElement(By.xpath("//button[text()='Login']")).click();

        Thread.sleep(10000);

        driver.quit();
    }
}

