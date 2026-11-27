# 22CSE72 SOFTWARE TESTING — CIE-2 COMPLETE EXAM GUIDE (Modules 3, 4 & 5)

> **Exam:** New Horizon College of Engineering — CIE Test II (50 Marks | 1 hr 30 min)  
> **Coverage:** All 10 Questions (Part A: Q1–Q3 Compulsory | Part B: Q4–Q10) in simple English with flows and infographics.

![Module 3 Acceptance and Scalability Infographic](./module3/infographic_m3_acceptance_scalability.jpg)
![CIE-2 Exam Cheat Sheet Module 4 and 5](./infographic_cie2_m4_m5_qa.jpg)

---

## PART A (Compulsory — 25 Marks)

### Q1 (10M | Mod 4): Regression Testing Process + Example
- **Meaning:** Re-running old test cases after a code change/fix to make sure existing features didn't break.
- **Flow:** `Code Change` ➔ `Smoke & Sanity Check` ➔ `Select Affected Tests (RTS)` ➔ `Minimize & Prioritize` ➔ `Execute Tests` ➔ `Report / Release`
- **Example:** In an **E-Commerce site**, adding a *Promo Coupon* feature requires re-running Cart, Shipping, and Payment regression tests to confirm checkout still works.

### Q2 (10M | Mod 5): Selenium WebDriver Architecture & Working Principle
- **Flow:** `Test Script (Java/Python)` ➔ `W3C WebDriver Protocol (HTTP/JSON)` ➔ `Browser Driver (ChromeDriver/GeckoDriver)` ➔ `Real Browser (Chrome/Firefox)`
- **Working Principle:**
  1. Test script calls a command (`driver.get(url)` or `click()`).
  2. Selenium sends it as an **HTTP + JSON** request via W3C WebDriver protocol.
  3. The **Browser Driver** translates it into native browser commands.
  4. The **Real Browser** executes the action and sends JSON results back.

### Q3 (5M | Mod 3): Acceptance Testing & 3 Categories of Acceptance Criteria
- **Meaning:** Final testing level before release to confirm the system meets business/user needs (Alpha, Beta, UAT).
- **3 Categories:**
  1. **Functional Criteria:** What the system does (features, workflows).
  2. **Non-Functional Criteria:** How well it performs (speed, security, scalability).
  3. **Business / Compliance Criteria:** Business rules, legal/regulatory compliance (PCI-DSS, GST).

---

## PART B (Answer Any 5 of 7 — 25 Marks)

### Q4 (5M | Mod 4): Execution Trace & 4 Key Features
- **Definition:** Runtime log of the exact code lines, functions, branches, and variable values executed during a test run.
- **4 Features:** (1) Line/Statement Coverage, (2) Function Call Sequence, (3) Variable State Tracking, (4) Timing/Performance Metrics.

### Q5 (5M | Mod 4): Iterative Testing Process + Continuous Feedback
- **Flow:** `Plan/Build Small Feature` ➔ `Test` ➔ `Feedback & Bug Log` ➔ `Fix & Improve` ➔ `Repeat Next Iteration`
- **Example (Food Delivery App):** Iteration 1 tests Login/Search (fixes slow search); Iteration 2 tests Cart/Payment (fixes tax math); Iteration 3 tests Live Tracking.

### Q6 (5M | Mod 4): Ad Hoc Testing Effectiveness & Comparison
- **Effectiveness:** Finds unexpected real-world edge cases (e.g., pressing Back during payment) that scripted tests miss.
- **Comparison:**
  - **Ad Hoc:** Unscripted, fast to start, creative, hard to repeat.
  - **Structured:** Pre-planned, documented, 100% repeatable, best for regression & compliance.

### Q7 (5M | Mod 5): Blockchain Testing Tools & Features
- **Hardhat / Truffle:** Smart contract unit & integration testing.
- **Ganache:** Local blockchain testnet (no real money spent).
- **MythX / Slither:** Security audits (catches Re-entrancy & overflow bugs).
- **Hyperledger Caliper:** Performance benchmarking (TPS & latency).

### Q8 (5M | Mod 5): Selenium Commands & Assertion Types
- **Definition:** Instructions in Selenium (`Command | Target | Value`) called Selenese.
- **3 Assertion Types:**
  1. `assert...` (Hard): Stops test immediately if it fails.
  2. `verify...` (Soft): Logs failure and continues test.
  3. `waitFor...`: Waits until element/condition becomes true.

### Q9 (5M | Mod 5): ML Model Testing Challenges
1. **Data Quality:** Missing values, duplicates, wrong labels.
2. **Model Accuracy:** Probabilistic outputs, hard to set strict pass/fail.
3. **Bias & Fairness:** Unbalanced data causes unfair predictions.
4. **Overfitting:** Memorizes training data, fails on unseen data.
5. **Model Interpretability:** Black-box models make debugging "why" a prediction happened difficult.

### Q10 (5M | Mod 3): Scalability Testing Scenario (300 vs 350 vs 500 Users)
- **Pass/Fail Result:**
  - **PASS** against stated minimum requirement (**300 users**), since it works up to 349 users.
  - **FAIL** against target scalability goal (**500 users**), since it crashes at 350 users.
- **Step-by-Step Flow:** `1. Baseline (50-100 users)` ➔ `2. Ramp Up (200 -> 300 -> 350)` ➔ `3. Find Bottleneck at 350 (CPU/DB/RAM)` ➔ `4. Optimize & Retest to 500+`.
