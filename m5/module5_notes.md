# MODULE 5: SOFTWARE TEST AUTOMATION (22CSE72.6)

![Module 5 Test Automation & Selenium IDE Infographic](./infographic_m5_automation_ide.jpg)

## 1. Introduction to Selenium

**What is Selenium?**
An open-source suite of tools used to **automate web browsers** (Chrome, Firefox, Edge, Safari) across Windows, macOS, and Linux.

### 1.1 Selenium IDE Installation
- **What is Selenium IDE?** A simple **Record & Playback** browser extension—great for beginners and quick prototypes (no heavy coding required).
- **Installation Flow:**
  1. Open Chrome or Firefox.
  2. Go to Chrome Web Store / Firefox Add-ons.
  3. Search for **"Selenium IDE"** and click **Add to Browser**.
  4. Click the Selenium IDE icon in the toolbar to launch it.

### 1.2 Recording and Running Test Cases using Selenium IDE

```mermaid
flowchart LR
    A["Open Selenium IDE"] --> B["Create New Project & Set Base URL"]
    B --> C["Click Record (Red Button)"]
    C --> D["Perform Actions in Browser"]
    D --> E["Stop Recording & Name Test"]
    E --> F["Click Play to Run Test"]
    F --> G["Check Green Pass / Red Fail Log"]
```

### 1.3 Selenium Commands (Selenese)
Commands in Selenium IDE are called **Selenese**. Every command has 3 parts: `Command | Target | Value`.

There are **3 types of Selenium Commands**:
1. **Actions** — Do something on the page (e.g., `open`, `click`, `type`, `select`).
   - If an Action fails, the test **stops**.
2. **Accessors** — Read/store values from the page into variables (e.g., `storeText`, `storeTitle`).
3. **Assertions** — Check if the actual result matches the expected result:
   - `assert...` (e.g., `assertText`): Stops the test immediately if it fails.
   - `verify...` (e.g., `verifyTitle`): Logs the failure and **continues** the test.
   - `waitFor...` (e.g., `waitForElementPresent`): Waits until a condition becomes true.

---

## 2. Software Test Automation

### 2.1 Fundamentals of Test Automation
- **What is it?** Using software tools and scripts to execute test cases automatically and compare actual vs expected results.
- **When to Automate:**
  - Repetitive regression tests
  - Data-driven tests (testing 100+ inputs)
  - Smoke tests on every build
- **When NOT to Automate:**
  - Ad hoc / exploratory testing
  - UI that changes every day
  - One-time tests

### 2.2 Design and Architecture for Automation
A good automation setup is built in **clean layers** so that if a button ID changes, you fix it in **one place**, not 50 scripts.

```mermaid
flowchart TB
    A["1. Test Scripts Layer<br/>(LoginTest, CheckoutTest)"] --> B["2. Framework & Business Logic<br/>(Page Object Model / Keyword / Data-Driven)"]
    B --> C["3. Object Repository & Test Data<br/>(Locators, Excel / JSON / CSV)"]
    C --> D["4. Execution Engine & Driver<br/>(TestNG / PyTest + WebDriver)"]
    D --> E["5. Reporting & Logs<br/>(HTML Reports, Screenshots on Fail)"]
```

**Common Framework Types:**
- **Linear (Record & Playback):** Simple, hard to maintain.
- **Modular:** Break app into reusable functions (e.g., `login()`, `logout()`).
- **Data-Driven:** Test data is stored outside code (Excel/CSV/JSON).
- **Keyword-Driven:** Actions are written as keywords (`CLICK`, `TYPE`) in a table.
- **Hybrid / Page Object Model (POM):** Combines modular + data-driven; each web page has its own class with locators and methods.

---

## 3. Introduction to WebDriver

![Module 5 Selenium WebDriver & Emerging Tech Testing Infographic](./infographic_m5_webdriver_emerging.jpg)

### 3.1 Selenium WebDriver Architecture
Unlike Selenium IDE, **WebDriver** lets you write real code (Java, Python, C#, JS) and directly controls the real browser.

```mermaid
flowchart LR
    A["Test Script<br/>(Java / Python / JS)"] -->|"Calls WebDriver API"| B["W3C WebDriver Protocol<br/>(HTTP + JSON)"]
    B -->|"Sends Commands"| C["Browser Driver<br/>(ChromeDriver / GeckoDriver)"]
    C -->|"Native Browser Actions"| D["Real Browser<br/>(Chrome / Firefox / Edge)"]
    D -->|"Returns Response"| C
    C -->|"JSON Response"| A
```

**How it works in 4 steps:**
1. Your **Test Script** runs a command like `driver.get("https://example.com")`.
2. Selenium converts it into a **W3C WebDriver HTTP/JSON** request.
3. The **Browser Driver** (e.g., `ChromeDriver`) receives the request and sends native commands to the browser.
4. The **Real Browser** performs the action and sends the result back as JSON.

### 3.2 Installation of Selenium WebDriver
**In Python (fastest):**
1. Install Python.
2. Run: `pip install selenium`
3. Modern Selenium (v4.6+) includes **Selenium Manager**, which automatically downloads the matching ChromeDriver/GeckoDriver for you!

**In Java (Maven):**
1. Install JDK and an IDE (Eclipse / IntelliJ).
2. Create a Maven project and add the `selenium-java` dependency in `pom.xml`.
3. Import `org.openqa.selenium.WebDriver` and `ChromeDriver` in your test class.

### 3.3 Challenges in Selenium WebDriver Automation
1. **Dynamic Web Elements:** IDs/classes change on every page reload (solved with smart XPath/CSS selectors).
2. **Synchronization (Timing) Issues:** Script clicks a button before the page finishes loading (solved with **Explicit Waits** `WebDriverWait`).
3. **Pop-ups, Alerts & Iframes:** WebDriver must explicitly switch context (`switchTo().alert()` or `switchTo().frame()`).
4. **CAPTCHA & OTP:** Intentionally blocks bots—cannot (and should not) be automated; use test environments with CAPTCHA disabled.
5. **File Upload / Download & OS Dialogs:** WebDriver only controls the browser, not Windows/Mac native file dialogs.
6. **Cross-Browser Differences:** A script passing on Chrome might behave differently on Safari or Firefox.

---

## 4. Testing in Emerging Technologies

### 4.1 Testing in Machine Learning (ML)
Traditional software has fixed rules (`if A then B`). **ML systems learn from data**, so outputs are probabilistic.

**What we test in ML:**
1. **Data Quality Testing:** Check for missing values, wrong labels, duplicates, and class imbalance.
2. **Model Performance Testing:** Check Accuracy, Precision, Recall, F1-Score on unseen test data.
3. **Overfitting / Underfitting:** Ensure the model generalizes to new data, not just memorizing training data.
4. **Bias & Fairness Testing:** Ensure the model treats different groups (age, gender, region) fairly.
5. **Data & Concept Drift:** Monitor if real-world data changes over time (causing accuracy to drop).
6. **Metamorphic Testing:** Check logical consistency (e.g., slightly brightening an image shouldn't change a cat into a dog).

**Flow:** `Validate Data` ➔ `Train & Evaluate Model` ➔ `Check Bias & Edge Cases` ➔ `Deploy & Monitor Drift`

---

### 4.2 Testing in Blockchain Technology
A **Blockchain** is a decentralized, immutable (cannot be edited once deployed) ledger running **Smart Contracts**.

**Why Blockchain testing is critical:** If you deploy a buggy smart contract, you **cannot patch it** easily and real money/tokens can be stolen.

**What we test in Blockchain:**
1. **Smart Contract Testing:** Unit & integration tests on local testnets (Hardhat, Truffle, Ganache) before mainnet deployment.
2. **Security & Vulnerability Testing:** Check for famous flaws like **Re-entrancy attacks**, integer overflow, and unauthorized access.
3. **Node & Network Testing:** Verify nodes sync properly and handle network delays or dropped peers.
4. **Consensus & Fork Testing:** Verify all nodes agree on the same transaction order.
5. **Performance & Gas Testing:** Measure transaction speed (TPS) and gas fees so contracts aren't too expensive to run.

**Flow:** `Write Smart Contract` ➔ `Unit Test on Local Chain` ➔ `Security & Gas Audit` ➔ `Deploy to Testnet` ➔ `Mainnet Release`

---

## 5. Case Study (Module 5): Selenium WebDriver & Emerging Tech

### Part A: E-Commerce Automation with Selenium WebDriver
1. **Design:** Use **Page Object Model (POM)** with `LoginPage.java`, `ProductPage.java`, and `CartPage.java`.
2. **Flow:**
   - Open Chrome via `ChromeDriver` ➔ Navigate to store URL.
   - Enter username & password ➔ Click Login ➔ Wait for dashboard (`WebDriverWait`).
   - Search `"Laptop"` ➔ Click first result ➔ Click `"Add to Cart"`.
   - Assert cart badge equals `"1"` ➔ Take screenshot on failure ➔ Generate TestNG/Allure HTML report.

### Part B: Applications in Emerging Technologies
- **AI/ML in Selenium:** Self-healing locators (if a button's ID changes, ML finds it by text/position instead of failing the test) and visual AI testing.
- **Blockchain (dApp) Testing:** Using Selenium WebDriver to automate Web3 frontend UIs (connecting test wallets like MetaMask on a testnet, signing transactions, and verifying on-chain UI status).


---

## 6. CIE-2 Exam Quick Q&A (Module 5 Questions)

![CIE-2 Exam Cheat Sheet Infographic](../infographic_cie2_m4_m5_qa.jpg)

### Q2 (10 Marks): Selenium WebDriver Architecture & Working Principle
- **Architecture:** `Test Script (Java/Python)` ➔ `W3C WebDriver Protocol (HTTP/JSON)` ➔ `Browser Driver (ChromeDriver/GeckoDriver)` ➔ `Real Browser (Chrome/Firefox)`
- **Working Principle (4 Steps):**
  1. Test script calls a WebDriver command (e.g., `driver.findElement(...).click()`).
  2. Client library converts it into an **HTTP + JSON** request using W3C WebDriver standard.
  3. The specific **Browser Driver** acts as a bridge and translates it into native browser actions.
  4. The real browser executes the action and sends a JSON response (pass/fail/data) back to the script.

### Q7 (5 Marks): Blockchain Testing Tools & How They Help
1. **Hardhat / Truffle:** Compile, deploy, and run automated unit tests on smart contracts.
2. **Ganache:** Creates a fast local blockchain testnet with fake ETH to test safely without spending real money.
3. **MythX / Slither:** Security analysis tools that detect vulnerabilities like **Re-entrancy attacks** and integer overflows.
4. **Hyperledger Caliper:** Benchmark tool that measures **performance** (Transactions Per Second / TPS and latency).

### Q8 (5 Marks): Selenium Commands & Types of Assertion Commands
- **Definition:** **Selenium Commands (Selenese)** are instructions given to Selenium to perform actions on a web page (`Command | Target | Value`).
- **Types of Assertion Commands:**
  1. **`assert` (Hard Assertion):** Checks a condition; if it fails, **stops** test execution immediately (e.g., `assertText`, `assertTitle`).
  2. **`verify` (Soft Assertion):** Checks a condition; if it fails, **logs the error and continues** the rest of the test (e.g., `verifyText`, `verifyElementPresent`).
  3. **`waitFor`:** Pauses execution until a condition becomes true or times out (e.g., `waitForElementPresent`).

### Q9 (5 Marks): Challenges in Testing Machine Learning (ML) Models
1. **Data Quality:** Missing values, noisy data, duplicates, or wrong labels ruin model learning.
2. **Model Accuracy:** Models are probabilistic (not 100% deterministic), making pass/fail thresholds harder to define.
3. **Bias & Fairness:** Unbalanced training data causes unfair predictions for certain groups.
4. **Overfitting:** Model memorizes training data and fails on real-world unseen data.
5. **Model Interpretability:** Complex models ("black boxes" like Deep Neural Networks) make it hard to explain *why* a prediction was made or how to debug a wrong output.
