import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;

// ============================================================================
// EXPERIMENT 9: List Total Number of Objects on a Web Page (Page 46-47 of Lab Manual)
// Program: CountElements.java
// Objective: Count total number of links and elements present on a web page
//
// Prerequisites:
//   1. ChromeDriver from: https://chromedriver.chromium.org
//   2. Selenium from: https://www.selenium.dev/downloads/
// ============================================================================

public class CountElements {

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
        // Step 4: Navigate to target website
        // ====================================================================
        driver.get("https://www.msn.com");

        // ====================================================================
        // Step 5: Find all link elements (<a> tags) on the page
        // findElements returns a list of all matching WebElements
        // ====================================================================
        List<WebElement> linksList = driver.findElements(By.xpath("//a"));

        // ====================================================================
        // Step 6: Count total number of links
        // ====================================================================
        int linkCount = linksList.size();
        System.out.println("Total number of links in the webpage: " + linkCount);

        // ====================================================================
        // Step 7: Find all elements on the page (using //* XPath)
        // ====================================================================
        List<WebElement> elementsList = driver.findElements(By.xpath("//*"));

        // ====================================================================
        // Step 8: Count total number of elements
        // ====================================================================
        int elementsCount = elementsList.size();
        System.out.println("Total number of elements in the webpage: " + elementsCount);

        // Note: Add driver.quit() to close the browser after execution
    }
}
