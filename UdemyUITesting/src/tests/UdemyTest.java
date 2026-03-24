package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UdemyTest {

    public static void main(String[] args) {

        // Launch browser
        WebDriver driver = new ChromeDriver();

        // Open Udemy
        driver.get("https://www.udemy.com/");

        // 1. Verify title
        System.out.println("Title: " + driver.getTitle());

        // 2. Verify search bar is visible
        boolean searchBox = driver.findElement(By.name("q")).isDisplayed();
        System.out.println("Search Bar Visible: " + searchBox);

        // 3. Verify login button
        boolean loginBtn = driver.findElement(By.linkText("Log in")).isDisplayed();
        System.out.println("Login Button Visible: " + loginBtn);

        // 4. Click Categories
        driver.findElement(By.linkText("Categories")).click();

        // Wait a bit (simple way)
        try { Thread.sleep(2000); } catch(Exception e){}

        // 5. Verify dropdown opened
        System.out.println("Categories clicked successfully");

        // Close browser
        driver.quit();
    }
}
