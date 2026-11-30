import java.util.concurrent.TimeUnit;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

// ============================================================================
// EXPERIMENT 12: Synchronization - Implicit and Explicit Wait (Page 55-58 of Lab Manual)
// Program: SynchronizationDemo.java
// Objective: Demonstrate synchronization using Implicit Wait and Explicit Wait
//
// HTML File Required:
//   - sample.html: Page with <h1 id="welcome">Welcome</h1>
//
// Two types of waits:
//   1. Implicit Wait: Tells WebDriver to poll the DOM for a certain amount of
//      time when trying to find an element
//   2. Explicit Wait: Tells WebDriver to wait for a specific condition to occur
//      before proceeding
//
// Prerequisites:
//   1. ChromeDriver from: https://chromedriver.chromium.org
//   2. Selenium from: https://www.selenium.dev/downloads/
// ============================================================================

public class SynchronizationDemo {

    // ========================================================================
    // PART 1: Implicit Wait Demonstration
    // ========================================================================
    public static void implicitWaitDemo() {

        // Text expected to be found on the page
        String eText = "Welcome";

        // Actual text variables for test results
        String aText_1 = ""; // Test 1 result
        String aText_2 = ""; // Test 2 result

        // Set ChromeDriver system property
        // ChromeDriver auto-managed by Selenium

        // Create ChromeDriver instance
        ChromeDriver driver = new ChromeDriver();

        // Maximize browser window
        driver.manage().window().maximize();

        // *** Using Implicit Wait ***
        // Set implicit wait of 10 seconds - applies to all findElement calls
        driver.get("file:///N:\\\\6 th sem\\\\st\\\\stlab\\\\12\\\\sample.html");
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));

        // *** Test 1 - Will Pass as element exists ***
        try {
            aText_1 = driver.findElement(By.id("welcome")).getText();
            if (aText_1.equals(eText)) {
                System.out.println("Test 1 Passed using Implicit Wait");
            }
        } catch (NoSuchElementException e) {
            System.out.println("Test 1 Failed using Implicit Wait");
        }

        // *** Test 2 - Will Fail after waiting for 10s as element doesn't exist ***
        try {
            aText_2 = driver.findElement(By.id("abcd")).getText();
            if (aText_2.equals(eText)) {
                System.out.println("Test 2 Passed using Implicit Wait");
            }
        } catch (NoSuchElementException e) {
            System.out.println("Test 2 Failed using Implicit Wait");
        }

        // Close browser;0
        driver.quit();
    }

    // ========================================================================
    // PART 2: Explicit Wait Demonstration
    // ========================================================================
    public static void explicitWaitDemo() {

        // Text expected to be found on the page
        String eText = "Welcome";

        // Actual text variables for test results
        String aText_1 = ""; // Test 1 result
        String aText_2 = ""; // Test 2 result

        // Set ChromeDriver system property
        // ChromeDriver auto-managed by Selenium

        // Create ChromeDriver instance
        ChromeDriver driver = new ChromeDriver();

        // Maximize browser window
        driver.manage().window().maximize();

        // Navigate to sample HTML page
        driver.get("file:///N:\\ST Lab\\sample.html");

        // *** Using Explicit Wait ***
        // Create WebDriverWait instance with 10 second timeout
        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));

        // *** Test 1 - Will Pass as element exists ***
        try {
            // Wait until element with id="welcome" is visible
            WebElement text_1 = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("welcome")));
            aText_1 = text_1.getText();
            if (aText_1.equals(eText)) {
                System.out.println("Test 1 Passed using Explicit Wait");
            }
        } catch (TimeoutException e) {
            System.out.println("Test 1 Failed using Explicit Wait");
        }

        // *** Test 2 - Will Fail after waiting for 10s as element doesn't exist ***
        try {
            // Wait until element with id="abcd" is visible
            WebElement text_2 = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("abcd")));
            aText_2 = text_2.getText();
            if (aText_2.equals(eText)) {
                System.out.println("Test 2 Passed using Explicit Wait");
            }
        } catch (TimeoutException e) {
            System.out.println("Test 2 Failed using Explicit Wait");
        }

        // Close browser
        driver.quit();
    }

    // ========================================================================
    // Main method - runs both implicit and explicit wait demos
    // ========================================================================
    public static void main(String[] args) {

        System.out.println("=== Implicit Wait Demo ===");
        implicitWaitDemo();

        System.out.println("\n=== Explicit Wait Demo ===");
        explicitWaitDemo();
    }
}

// ============================================================================
// HTML Code for sample.html (save as sample.html in N:\6 th sem\st\stlab\12\)
// ============================================================================

/*
 * <h1 id="welcome">Welcome</h1>
 */
