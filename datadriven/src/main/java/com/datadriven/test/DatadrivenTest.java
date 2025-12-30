package com.datadriven.test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import com.excel.utility.Xls_Reader;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

public class DatadrivenTest {

    public static void closePopups(WebDriver driver) {

        // Close cookie popup ("Got It")
        try {
            driver.findElement(By.xpath("//button[contains(text(),'Got')]")).click();
            System.out.println("Cookie popup closed.");
        } catch (Exception e) {
            System.out.println("Cookie popup not found.");
        }

        // Close chat popup
        try {
            driver.findElement(By.xpath("//div[contains(@class,'chat')]//button")).click();
            System.out.println("Chat popup closed.");
        } catch (Exception e) {
            System.out.println("Chat popup not found.");
        }

        // Scroll up slightly
        try {
            ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,-200)");
        } catch (Exception e) {}
    }

    public static void main(String[] args) throws Exception {

        Xls_Reader reader = new Xls_Reader("C:\\Users\\veera\\OneDrive\\Documents\\JavaTraining\\datadriven\\src\\main\\java\\com\\test\\data\\amazondata.xlsx");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        for (int i = 2; i <= reader.getRowCount("Sheet1"); i++) {

            driver.get("https://www.signupgenius.com/");
            Thread.sleep(1200); // wait for popup

            closePopups(driver);  // only THIS

            // Click "Create Account"
            driver.findElement(By.xpath("//a[@class='show-d btn btn-primary']")).click();

            // Read and fill Excel data
            String firs = reader.getCellData("Sheet1", "firstname", i);
            driver.findElement(By.id("firstNameId")).sendKeys(firs);

            String last = reader.getCellData("Sheet1", "lastname", i);
            driver.findElement(By.id("lastNameId")).sendKeys(last);

            String mail = reader.getCellData("Sheet1", "email", i);
            driver.findElement(By.id("myEmailId")).sendKeys(mail);

            String pwd = reader.getCellData("Sheet1", "password", i);
            driver.findElement(By.id("pwordId")).sendKeys(pwd);
            closePopups(driver); 

           // driver.findElement(By.xpath("//input[@value='Register Now']")).click();

           // System.out.println("Solve recaptcha manually...");
           // Thread.sleep(15000);
        }

        driver.quit();
    }
}
