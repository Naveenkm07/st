import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

// ============================================================================
// EXPERIMENT 8: Automated Selenium Script to Login into a Web Page (Page 44-45 of Lab Manual)
// Program: LoginTest.java
// Objective: Automate login functionality using Selenium WebDriver with Java
//
// Prerequisites:
//   1. Download ChromeDriver from: https://chromedriver.chromium.org
//   2. Download Selenium from: https://www.selenium.dev/downloads/
//   3. Add Selenium JAR files to project build path
//
// HTML Files Required:
//   - login.html: Login form page
//   - loginSuccess.html: Success page after login
// ============================================================================

public class LoginTest {

    public static void main(String[] args) {

        // ====================================================================
        // Step 1: Set ChromeDriver system property
        // Replace the path with the actual location of chromedriver.exe
        // ====================================================================
        // System.setProperty("webdriver.chrome.driver", "...");
// Selenium 4 auto-downloads matching ChromeDriver via Selenium Manager

        // ====================================================================
        // Step 2: Create ChromeDriver instance
        // ====================================================================
        ChromeDriver driver = new ChromeDriver();

        // ====================================================================
        // Step 3: Maximize browser window
        // ====================================================================
        driver.manage().window().maximize();

        // ====================================================================
        // Step 4: Navigate to the login page
        // Replace with actual path to login.html
        // ====================================================================
        driver.get("file:///N:\\6 th sem\\st\\stlab\\8\\login.html");

        // ====================================================================
        // Step 5: Enter username
        // Locate element by name attribute "username"
        // ====================================================================
        driver.findElement(By.name("username")).sendKeys("rahulmd");

        // ====================================================================
        // Step 6: Enter password
        // Locate element by name attribute "password"
        // ====================================================================
        driver.findElement(By.name("password")).sendKeys("12345");

        // ====================================================================
        // Step 7: Click submit button
        // Locate element by name attribute "submit"
        // ====================================================================
        driver.findElement(By.name("submit")).click();

        // Note: Browser remains open. Add driver.quit() to close it.
    }
}

// ============================================================================
// HTML Code for login.html (save as login.html in N:\6 th sem\st\stlab\8\)
// ============================================================================

/*
<form action="loginSuccess.html">
  <label><b>Username</b></label>
  <input name="username" type="text" required>
  <br/>
  <label><b>Password</b></label>
  <input name="password" type="password" required>
  <br/>
  <button name="submit" type="submit">Login</button>
</form>

// ============================================================================
// HTML Code for loginSuccess.html (save as loginSuccess.html)
// ============================================================================

<h1>Login Successful!</h1>
*/