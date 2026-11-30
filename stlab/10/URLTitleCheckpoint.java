import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

// ============================================================================
// EXPERIMENT 10: URL and Title Checkpoint (Page 48-50 of Lab Manual)
// Program: URLTitleCheckpoint.java
// Objective: Demonstrate URL and title verification using Selenium checkpoints
//
// This program:
//   1. Navigates to Wikipedia and verifies the URL matches
//   2. Navigates to Google and verifies the title matches
//
// Prerequisites:
//   1. ChromeDriver from: https://chromedriver.chromium.org
//   2. Selenium from: https://www.selenium.dev/downloads/
// ============================================================================

public class URLTitleCheckpoint {

    public static void main(String[] args) {

        // ====================================================================
        // Step 1: Set ChromeDriver system property
        // ====================================================================
        // ChromeDriver auto-managed by Selenium

        // ====================================================================
        // Step 2: Create ChromeDriver instance
        // ====================================================================
        ChromeDriver driver = new ChromeDriver();

        // ====================================================================
        // Step 3: Maximize browser window
        // ====================================================================
        driver.manage().window().maximize();

        // ====================================================================
        // PART 1: URL Checkpoint - Verify Wikipedia URL
        // ====================================================================

        // Navigate to Wikipedia
        driver.get("https://en.wikipedia.org/wiki/Wikipedia");

        // Get the current URL from the browser
        String url = driver.getCurrentUrl();

        // Print the current URL
        System.out.println("Current URL: " + url);

        // Verify URL matches expected value
        if (url.equals("https://en.wikipedia.org/wiki/Wikipedia")) {
            System.out.println("URL matches!");
        } else {
            System.out.println("URL doesn't match.");
        }

        // ====================================================================
        // PART 2: Title Checkpoint - Verify Google Page Title
        // ====================================================================

        // Navigate to Google
        driver.get("https://www.google.com");

        // Get the page title from the browser
        String title = driver.getTitle();

        // Print the current title
        System.out.println("Current Title: " + title);

        // Verify title matches expected value
        if (title.equals("Google")) {
            System.out.println("Title matches!");
        } else {
            System.out.println("Title doesn't match.");
        }

        // Note: Add driver.quit() to close the browser after execution
    }
}
