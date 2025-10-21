package com.orangehrm.test;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OrangeHRMJobTest {

    public static void main(String[] args) throws InterruptedException {
       

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

       
        driver.get("https://opensource-demo.orangehrmlive.com/");

        
        WebElement username = driver.findElement(By.id("txtUsername"));
        WebElement password = driver.findElement(By.id("txtPassword"));
        WebElement loginButton = driver.findElement(By.id("btnLogin"));

        username.sendKeys("Admin");
        password.sendKeys("admin123");

        System.out.println("Login button enabled: " + loginButton.isEnabled());
        loginButton.click();

        
        Thread.sleep(2000); // Wait for page to load
        String currentUrl = driver.getCurrentUrl();
        System.out.println("Current URL: " + currentUrl);
        if (currentUrl.contains successfully.");
        }

        
        driver.findElement(By.id("menu_admin_viewAdminModule")).click();
        Thread.sleep(1000);
        driver.findElement(By.id("menu_admin_Job")).click();
        Thread.sleep(1000);
        driver.findElement(By.id("menu_admin_viewJobTitleList")).click();

        
        driver.findElement(By.id("btnAdd")).click();
        Thread.sleep(1000);
        driver.findElement(By.id("jobTitle_jobTitle")).sendKeys("Automation Tester");
        driver.findElement(By.id("btnSave")).click();

        
        driver.findElement(By.id("welcome")).click();
        Thread.sleep(1000);
        driver.findElement(By.linkText("Logout")).click();

        driver.quit();
    }
}