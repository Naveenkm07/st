================================================================================
SELENIUM SETUP INSTRUCTIONS FOR ST LAB (22CSL72)
================================================================================

Your system has:
- Chrome: C:\Program Files\Google\Chrome\Application\chrome.exe
- ChromeDriver: C:\Users\indar\.cache\selenium\chromedriver\win64\153.0.8010.52\chromedriver.exe
               C:\Users\indar\.cache\selenium\chromedriver\win64\154.0.8037.92\chromedriver.exe
- Java: 26.0.2

================================================================================
STEP 1: Download Selenium JARs
================================================================================

Option A - From Maven Central (browser):
  1. Go to: https://repo1.maven.org/maven2/org/seleniumhq/selenium/
  2. Navigate to: selenium-java/4.18.1/
  3. Download: selenium-java-4.18.1.jar
  4. Also download all dependency JARs listed in the POM

Option B - From Selenium official site:
  1. Go to: https://www.selenium.dev/downloads/
  2. Download the Selenium Client & WebDriver Language Bindings for Java
  3. Extract all JAR files

Option C - Selenium Server standalone (includes everything):
  1. Go to: https://github.com/SeleniumHQ/selenium/releases
  2. Download: selenium-server-4.x.x.jar from the latest release

Place all JAR files in: N:\6 th sem\st\stlab\lib\

================================================================================
STEP 2: Update ChromeDriver Path in Java Files
================================================================================

The Java files currently use:
  System.setProperty("webdriver.chrome.driver", "R:\\ST Lab\\Jar\\chromedriver.exe");

Change this to match your ChromeDriver location. For example:
  System.setProperty("webdriver.chrome.driver", 
    "C:\\Users\\indar\\.cache\\selenium\\chromedriver\\win64\\154.0.8037.92\\chromedriver.exe");

Files to update:
  - stlab\8\LoginTest.java
  - stlab\9\CountElements.java
  - stlab\10\URLTitleCheckpoint.java
  - stlab\11\MultiSelectDropdown.java
  - stlab\12\SynchronizationDemo.java

================================================================================
STEP 3: Compile and Run Java Programs
================================================================================

Compile (from stlab directory):
  javac -cp "lib/*" 8\LoginTest.java
  javac -cp "lib/*" 9\CountElements.java
  javac -cp "lib/*" 10\URLTitleCheckpoint.java
  javac -cp "lib/*" 11\MultiSelectDropdown.java
  javac -cp "lib/*" 12\SynchronizationDemo.java

Run (from stlab directory):
  java -cp ".;lib/*" LoginTest
  java -cp ".;lib/*" CountElements
  java -cp ".;lib/*" URLTitleCheckpoint
  java -cp ".;lib/*" MultiSelectDropdown
  java -cp ".;lib/*" SynchronizationDemo

================================================================================
STEP 4: HTML Files Locations
================================================================================

Make sure these HTML files exist:
  - stlab\8\login.html        (for LoginTest)
  - stlab\8\loginSuccess.html (for LoginTest)
  - stlab\11\multiselect.html (for MultiSelectDropdown)
  - stlab\12\sample.html      (for SynchronizationDemo)

Update the file:/// paths in Java files to match your actual locations.
Current paths use: file:///R:\\ST Lab\...
Change to: file:///N:\6 th sem\st\stlab\8\login.html  (etc.)

================================================================================
STEP 5: ChromeDriver Version Match
================================================================================

Your ChromeDriver versions:
  - 153.0.8010.52
  - 154.0.8037.92

Check your Chrome version at: chrome://settings/help
Make sure ChromeDriver matches your Chrome major version.

================================================================================
EXAMPLE: Running Experiment 8 (Login Test)
================================================================================

1. Open command prompt in: N:\6 th sem\st\stlab\
2. Compile: javac -cp "lib/*" 8\LoginTest.java
3. Run:     java -cp ".;lib/*" LoginTest

The browser will open, navigate to login.html, enter credentials, and click submit.

================================================================================
NOTE: Programs in folders 1-7 are pure Java (no Selenium needed)
      Compile with: javac 1\ATMSystem.java
      Run with:     java ATMSystem
================================================================================
