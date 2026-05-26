package com.studentapp.StudentAppApplication;

import org.apache.tomcat.util.http.fileupload.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
import java.io.File;
import java.net.URLEncoder;
import io.github.bonigarcia.wdm.WebDriverManager;

public class WhatsAppPersistentSession {

    public static void main(String[] args) throws InterruptedException {
        List<String> absentNumbers = List.of(
                "919059612419",
                "919866810344",
                "916303060078",
                "919381574024",
                "919985626888"
        );

        String message = "Hello CSM student!!!Today you were absent. Please contact your teacher.";

        // Setup WebDriver
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-infobars");
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("user-data-dir=C:\\Users\\Kanaka Durga\\AppData\\Local\\Google\\Chrome\\User Data\\Default");

        WebDriver driver = new ChromeDriver(options);

        try {
            // Open WhatsApp Web
            driver.get("https://web.whatsapp.com");
            
            // Wait for QR scan if needed (up to 60 seconds)
            WebDriverWait loginWait = new WebDriverWait(driver, Duration.ofSeconds(60));
            try {
                loginWait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[@contenteditable='true'][@data-tab='3']")));
                System.out.println("✅ WhatsApp Web is ready. Sending messages...");
                
                // Initial delay after login
                Thread.sleep(3000);
            } catch (Exception e) {
                System.out.println("⚠️ QR code not scanned within 60 seconds");
                return;
            }

            // Process each number
            for (String number : absentNumbers) {
                System.out.println("Processing number: " + number);
                
                // Open chat with this number
                String chatUrl = "https://web.whatsapp.com/send?phone=" + number;
                driver.get(chatUrl);
                
                try {
                    // Wait for chat to fully load
                    WebDriverWait chatWait = new WebDriverWait(driver, Duration.ofSeconds(20));
                    
                    // Wait for input box to be clickable
                    WebElement inputBox = chatWait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[@contenteditable='true'][@data-tab='10']")));
                    
                    // Clear and type the message
                    inputBox.click();
                    inputBox.clear();
                    inputBox.sendKeys(message);
                    
                    // Extra delay to ensure message is fully typed
                    Thread.sleep(1000);
                    
                    // NEW: Alternative approach to find and click send button
                    clickSendButton(driver);
                    
                    System.out.println("✅ Message sent to: " + number);
                    
                    // Wait before next message
                    Thread.sleep(5000);
                    
                } catch (Exception e) {
                    System.out.println("❌ Failed to send to " + number + ": " + e.getMessage());
                    // Take screenshot for debugging
                    // takeScreenshot(driver, "error_"+number);
                }
            }
        } catch (Exception e) {
            System.out.println("⚠️ Critical error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            Thread.sleep(5000);
            driver.quit();
            System.out.println("✅ All messages processed. Session closed.");
        }
    }
    
    // NEW: Special method to handle send button clicking
    private static void clickSendButton(WebDriver driver) throws InterruptedException {
        // Try multiple approaches to find and click the send button
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Approach 1: Standard send button
        try {
            WebElement sendButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@aria-label='Send']")));
            sendButton.click();
            return;
        } catch (Exception e) {
            System.out.println("Standard send button not found, trying alternative");
        }
        
        // Approach 2: Alternative send button locator
        try {
            WebElement sendButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[@data-icon='send']")));
            sendButton.click();
            return;
        } catch (Exception e) {
            System.out.println("Alternative send button not found, trying JS click");
        }
        
        // Approach 3: JavaScript click as last resort
        try {
            WebElement sendButton = driver.findElement(By.xpath("//button[@aria-label='Send']"));
            ((JavascriptExecutor)driver).executeScript("arguments[0].click();", sendButton);
            return;
        } catch (Exception e) {
            System.out.println("JS click also failed");
            throw new RuntimeException("Could not click send button");
        }
    }
    
    // Helper method for screenshots
    // private static void takeScreenshot(WebDriver driver, String filename) {
    //     try {
    //         File screenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
    //         FileUtils.copyFile(screenshot, new File(filename + ".png"));
    //         System.out.println("Screenshot saved as: " + filename + ".png");
    //     } catch (Exception e) {
    //         System.out.println("Failed to take screenshot: " + e.getMessage());
    //     }
    // }
}