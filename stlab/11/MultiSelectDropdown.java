import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

// ============================================================================
// EXPERIMENT 11: Select and Deselect Multi-Select Dropdown (Page 51-54 of Lab Manual)
// Program: MultiSelectDropdown.java
// Objective: Demonstrate selecting and deselecting options from a multi-select dropdown
//
// HTML File Required:
//   - multiselect.html: Page with a multi-select <select> element
//
// Prerequisites:
//   1. ChromeDriver from: https://chromedriver.chromium.org
//   2. Selenium from: https://www.selenium.dev/downloads/
// ============================================================================

public class MultiSelectDropdown {

    public static void main(String[] args) throws InterruptedException {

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
        // Step 4: Navigate to the multiselect HTML page
        // ====================================================================
        driver.get("file:///N:/6 th sem/st/stlab/11/multiselect.html");

        // ====================================================================
        // Step 5: Locate the multi-select element by ID and create Select object
        // The Select class provides methods for handling <select> elements
        // ====================================================================

    }================================================================
    // Step 6: Display all available options in the dropdown
    // ====================================================================
    System.out.println("The multiselect options are: ");

    List<WebElement> options = select.getOptions();for(
    WebElement option:options)
    {
        System.out.println(option.getText());
    }

    // ====================================================================
    // Step 7: Check if the element supports multiple selection
    // ====================================================================
    System.out.println("Is the selected element a multiselect element?: "+select.isMultiple());

    // ====================================================================
    // Step 8: Select options using different methods
    // ====================================================================
    if(select.isMultiple())
    {

            // Select option by index (index 2 = third option)
            System.out.println("Selecting option ECE using its index.");
            select.selectByIndex(2);
            Thread.sleep(4000);  // Wait to observe selection

            // Select option by value attribute value "ise"
            System.out.println("Selecting option ISE using its value.");
            select.selectByValue("ise");
            Thread.sleep(4000);

            // Select option by visible text "CSE"
            System.out.println("Selecting option CSE using its visible text.");
            select.selectByVisibleText("CSE");
            Thread.sleep(4000);

            // ====================================================================
            // Step 9: Display all currently selected options
            // ====================================================================
            System.out.println("The selected options are: ");
            options = select.getAllSelectedOptions();
            for (WebElement option : options) {
                System.out.println(option.getText());
            }

            // ====================================================================
            // Step 10: Deselect options using different methods
            // ====================================================================
            System.out.println("Deselecting option ECE using its index.");
            select.deselectByIndex(2);
            Thread.sleep(4000);

            System.out.println("Deselecting option ISE using its value.");
            select.deselectByValue("ise");
            Thread.sleep(4000);

            // ====================================================================
            // Step 11: Display selected options after partial deselection
            // ====================================================================
            System.out.println("The selected values after d
            \eselecting some options are: ");
            options = select.getAllSelectedOptions();
            for (WebElement option : options) {
                System.out.println(option.getText());
            }

            // ====================================================================
            // Step 12: Deselect all options
            // ====================================================================
            System.out.println("Deselecting all options.");
            select.deselectAll();
        }

    // Note: Add driver.quit() to close the browser after execution
}}

// ============================================================================
// HTML Code for multiselect.html (save as multiselect.html in N:\6 th
// sem\st\stlab\11\)
// ============================================================================

/*
 * <h1>Select and Deselect Departments</h1>
 * <form>
 * <select multiple name="depts" id="depts">
 * <option value="cse">CSE</option>
 * <option value="ise">ISE</option>
 * <option value="ece">ECE</option>
 * <option value="eee">EEE</option>
 * </select>
 * </form>
 */
