# MODULE 4: REGRESSION TESTING & AD HOC TESTING

![Module 4 Regression Testing Infographic](./infographic_m4_regression.jpg)

## 1. Regression Testing

### 1.1 What is Regression Testing?
When developers fix a bug or add a new feature, old working features might accidentally break. **Regression testing** means re-running old test cases after a code change to make sure existing features still work properly.

### 1.2 Regression Test Process (Flow)

```mermaid
flowchart LR
    A["Code Change / Bug Fix"] --> B["Smoke & Sanity Test"]
    B --> C["Select Regression Tests"]
    C --> D["Minimize / Prioritize Suite"]
    D --> E["Execute Tests"]
    E --> F{"Any Failure?"}
    F -- Yes --> G["Report Bug & Fix"]
    G --> A
    F -- No --> H["Release Build"]
```

**Steps in simple words:**
1. **Detect Change:** Identify which files or modules were modified.
2. **Smoke & Sanity Check:** Verify the new build is stable enough for full testing.
3. **Select Tests:** Pick only the test cases related to the changed code and its dependencies.
4. **Minimize & Prioritize:** Remove duplicate tests and run high-risk tests first.
5. **Execute & Report:** Run the selected tests (usually automated) and log any new bugs.

---

### 1.3 Initial Smoke and Sanity Test

Before running a huge regression suite, testers do a quick health check:

| Feature | Smoke Testing | Sanity Testing |
| :--- | :--- | :--- |
| **Goal** | Check if the **whole build** is stable | Check if a **specific bug fix / feature** works |
| **Depth** | Broad & Shallow (covers main flows) | Narrow & Deep (covers one area deeply) |
| **When** | On every **new build** | After **minor changes or bug fixes** |
| **Example** | App opens, login works, home page loads | Fixed "Apply Coupon" button calculates discount correctly |

**Flow:** `New Build` ➔ `Smoke Test (Pass?)` ➔ `Sanity Test on Fix (Pass?)` ➔ `Full Regression Suite`

---

### 1.4 Selection of Regression Tests
Running *every* test case (Retest-All) takes too much time and money. **Test Selection** picks only the test cases that are affected by the code change.

**3 Main Strategies:**
1. **Retest-All:** Run 100% of test cases (slow, expensive, safest).
2. **Regression Test Selection (RTS):** Run only tests that touch modified code.
3. **Test Case Prioritization:** Sort tests so critical/high-risk tests run first.

---

### 1.5 Execution Trace
- **Simple Meaning:** An **Execution Trace** is a log/record of the exact lines of code, functions, or branches that a test case executes when it runs.
- **Why we use it:** If `Test_A` runs lines `10–25` and `Test_B` runs lines `50–80`, and a developer edits line `15`, the execution trace tells us we only need to re-run `Test_A`!
- **Flow:** `Run Test` ➔ `Record Executed Lines/Functions` ➔ `Map Test ↔ Code` ➔ `Pick Tests Matching Changed Lines`

---

### 1.6 Dynamic Slicing
- **Simple Meaning:** **Dynamic Slicing** finds only the exact statements in a program that actually affected a specific variable or output **during a particular test run** (for a given input).
- **Static vs Dynamic:** Static slicing looks at all possible paths in code; **Dynamic slicing** looks only at the path that *actually ran* for that test input (much smaller and more accurate).
- **Flow:** `Pick Failing Output / Variable` ➔ `Trace Actual Execution` ➔ `Keep Only Statements That Affected It` ➔ `Debug or Select Tests`

---

### 1.7 Test Minimization (Test Suite Reduction)
- **Simple Meaning:** Over time, test suites collect duplicate tests that check the exact same code. **Test Minimization** removes redundant test cases while keeping the **same code/requirement coverage**.
- **Example:** If `T1` covers `{L1, L2}`, `T2` covers `{L2, L3}`, and `T3` covers `{L1, L2, L3}`, then `T3` alone covers everything—`T1` and `T2` can be removed from the regression run.
- **Flow:** `Collect All Tests + Coverage` ➔ `Find Overlapping Coverage` ➔ `Drop Redundant Tests` ➔ `Smaller, Faster Suite`

---

### 1.8 Tools for Regression Testing
- **UI / Web Automation:** Selenium, Playwright, Cypress
- **Unit & Test Runners:** JUnit (Java), TestNG (Java), PyTest (Python)
- **CI/CD Automation:** Jenkins, GitHub Actions, GitLab CI (automatically runs regression tests on every code push)

---

## 2. Ad Hoc Testing

![Module 4 Ad Hoc Testing & E-Commerce Case Study Infographic](./infographic_m4_adhoc.jpg)

**What is Ad Hoc Testing?**
Informal, unscripted testing done **without** pre-written test cases or rigid plans. Testers use experience, creativity, and intuition to break the software.

```mermaid
flowchart TD
    A["Ad Hoc Testing"] --> B["Pair Testing<br/>2 testers, 1 screen"]
    A --> C["Exploratory Testing<br/>Learn + Design + Test together"]
    A --> D["Iterative Testing<br/>Quick repeat cycles after fixes"]
    A --> E["Defect Seeding<br/>Inject known bugs to measure quality"]
```

### 2.1 Pair Testing
- **Simple Meaning:** Two people sit together at **one computer** to test the software.
- **Roles:**
  - **Driver:** Controls the keyboard/mouse and executes actions.
  - **Navigator:** Observes, thinks of edge cases, takes notes, and suggests ideas.
- **Benefit:** Finds more bugs faster because two minds challenge each other in real time.

### 2.2 Exploratory Testing
- **Simple Meaning:** Learning about the app, designing tests, and executing them **all at the same time**.
- **Flow:** `Set a Time-Boxed Charter (e.g., 45 min on Checkout)` ➔ `Explore App` ➔ `Try Edge Cases` ➔ `Note Bugs & Insights` ➔ `Debrief`
- **Difference from pure Ad Hoc:** Exploratory testing has a clear goal/charter and notes, whereas pure ad hoc is completely random.

### 2.3 Iterative Testing
- **Simple Meaning:** Testing in **short, repeated cycles**. After each small change or bug fix, you immediately test again, learn from the result, and refine your next test.
- **Flow:** `Test` ➔ `Find Bug` ➔ `Quick Fix` ➔ `Re-test & Expand` ➔ `Repeat`

### 2.4 Defect Seeding (Fault Injection / Mutation)
- **Simple Meaning:** Intentionally putting a known number of **fake/dummy bugs** into the software *before* testing, without telling the testers.
- **Why?** To measure how effective the test suite or testing team is!
- **Formula (Lincoln Index idea):**
  If you seed $S = 10$ bugs, and testers find $8$ of those seeded bugs ($80\%$) plus $20$ real bugs, you can estimate how many real bugs might still be hiding.
- **Flow:** `Inject Known Bugs (S)` ➔ `Run Testing` ➔ `Count Seeded Bugs Found` ➔ `Estimate Test Effectiveness & Remaining Real Bugs`

---

## 3. Case Study (Module 4): E-Commerce Website

**Scenario:** An online store releases a new **Promo Coupon** feature and fixes a **Cart Quantity** bug.

| Phase | Testing Type | What We Do on the E-Commerce Site |
| :--- | :--- | :--- |
| **1. Build Check** | **Smoke Test** | Open website, search a product, login, open cart page. |
| **2. Fix Check** | **Sanity Test** | Change cart quantity from 1 to 3 and check if total price updates correctly. |
| **3. Safety Check** | **Regression Test** | Re-run automated tests for Login, Wishlist, Address, Shipping, and Payment so the coupon change didn't break checkout. |
| **4. Creative Check** | **Ad Hoc / Exploratory** | Apply an expired coupon, click browser **Back** during payment, open 2 tabs and remove the item in one tab while paying in the other. |


---

## 4. CIE-2 Exam Quick Q&A (Module 4 Questions)

![CIE-2 Exam Cheat Sheet Infographic](../infographic_cie2_m4_m5_qa.jpg)

### Q1 (10 Marks): Regression Testing Process + Example
- **Definition:** Re-running existing tests after code changes to ensure old features didn't break.
- **Flow:** `Code Change` ➔ `Smoke & Sanity Check` ➔ `Select Affected Tests (RTS)` ➔ `Minimize & Prioritize` ➔ `Execute Automated Suite` ➔ `Log Bugs / Release`
- **Exam Example:** In an **E-Commerce app**, adding a new *Promo Coupon* feature requires re-running Cart, Shipping, and Payment regression tests to confirm checkout still works.

### Q4 (5 Marks): Execution Trace & 4 Key Features
- **Definition:** An **Execution Trace** is a runtime log that records the exact sequence of lines, functions, branches, and variable values executed when a test case runs.
- **4 Key Features:**
  1. **Line / Statement Coverage:** Shows exactly which code lines ran.
  2. **Function Call Sequence:** Records the order in which methods/functions were called.
  3. **Variable State Tracking:** Captures variable values at runtime to spot wrong data.
  4. **Timing & Performance Data:** Measures how long each function took (helps find slow bottlenecks).

### Q5 (5 Marks): Iterative Testing Applied to an Application
- **How it works:** Instead of waiting until the end, testing happens in **short, repeated cycles** alongside development.
- **Example (Food Delivery App):**
  - *Iteration 1:* Build & test Login/Search ➔ Feedback: slow search ➔ Fix indexing.
  - *Iteration 2:* Build & test Cart/Checkout ➔ Feedback: wrong tax calculation ➔ Fix & re-test.
  - *Iteration 3:* Build & test Live Tracking ➔ Continuous feedback improves quality at every step.

### Q6 (5 Marks): Ad Hoc Testing Effectiveness & Comparison
- **Effectiveness:** Great at catching **unexpected, real-world failures** (e.g., double-clicking Pay, pressing Back mid-checkout) that scripted tests miss.

| Feature | Ad Hoc Testing | Structured Testing |
| :--- | :--- | :--- |
| **Planning** | Unscripted, no formal test cases | Pre-planned test cases & documentation |
| **Speed** | Very fast to start | Slower (needs design & setup) |
| **Repeatability** | Hard to repeat exact steps | 100% repeatable & traceable |
| **Best For** | Finding weird edge-case bugs quickly | Compliance, regression & full coverage |
