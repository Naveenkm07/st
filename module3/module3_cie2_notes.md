# MODULE 3 (CIE-2 EXAM FOCUS): ACCEPTANCE & SCALABILITY TESTING

![Module 3 Acceptance and Scalability Testing Infographic](./infographic_m3_acceptance_scalability.jpg)

---

## Q3 (5 Marks): Acceptance Testing & Three Categories of Acceptance Criteria

### 1. What is Acceptance Testing? (Simple English)
**Acceptance Testing** is the **final level of software testing** done before releasing the software to real users. Its main goal is to check whether the system meets business requirements and is **ready for delivery/deployment**.

- **Who does it?** End users, clients, or QA acting on behalf of the customer (Alpha & Beta testing, UAT).
- **Flow:**

```mermaid
flowchart LR
    A["System Testing Passed"] --> B["Define Acceptance Criteria"]
    B --> C["Execute User Acceptance Tests (UAT)"]
    C --> D{"Criteria Met?"}
    D -- Yes --> E["Sign-off & Release"]
    D -- No --> F["Fix Issues & Retest"]
```

### 2. Three Categories of Acceptance Criteria
1. **Functional Criteria:**
   - Checks *what the system does* (features, user workflows, inputs/outputs).
   - *Example:* "User must be able to reset password via email OTP within 30 seconds."
2. **Non-Functional Criteria:**
   - Checks *how well the system performs* (speed, security, usability, scalability, reliability).
   - *Example:* "Website must support 300 concurrent users with response time under 2 seconds."
3. **Business / Compliance Criteria:**
   - Checks *business rules, legal/regulatory standards, and ROI*.
   - *Example:* "All payment transactions must follow PCI-DSS encryption and GST tax rules."

---

## Q10 (5 Marks): Scalability Testing Scenario & Step-by-Step Capability Finding

### 1. Given Problem Statement
- **Target Goal (Expected):** 500 concurrent users
- **Failure Point Observed:** Fails at 350 concurrent users
- **Stated Minimum Requirement:** 300 concurrent users

### 2. Pass or Fail Computation
- **Against Stated Minimum Requirement (300 users):** **PASS** — because the system runs fine up to 349 users, which is above the minimum 300-user requirement.
- **Against Target / Future Goal (500 users):** **FAIL** — because it crashes at 350 users, failing to scale to the 500-user target.

> **Exam Tip:** State **both** clearly! ("Meets the minimum 300-user requirement [PASS], but fails the 500-user scalability target [FAIL] at 350 users.")

### 3. Step-by-Step Scalability Testing Process (Flow)

```mermaid
flowchart LR
    A["1. Baseline Test<br/>(50-100 Users)"] --> B["2. Ramp Up Load<br/>(200 -> 300 -> 350)"]
    B --> C["3. Detect Failure<br/>(350 Users Bottleneck)"]
    C --> D["4. Analyze Metrics<br/>(CPU, RAM, DB, Latency)"]
    D --> E["5. Optimize & Retest<br/>(Scale to 500+ Users)"]
```

**Step-by-Step Execution:**
1. **Define Metrics & Environment:** Set up a production-like test environment and monitor CPU, memory, response time, throughput, and error rate.
2. **Baseline Test:** Run with a small load (e.g., 50–100 users) to confirm normal response time.
3. **Incremental Load Ramp-Up:** Gradually increase users (`100 -> 200 -> 300 -> 350 -> 400 -> 500`) using tools like JMeter or Gatling.
4. **Identify Breaking Point (350 Users):** Note the exact metric that breaks (e.g., DB connection pool full, CPU 100%, or HTTP 503 errors).
5. **Tune & Repeat:** Fix the bottleneck (add caching, DB indexing, or horizontal scaling) and re-run the ramp-up until 500+ concurrent users pass cleanly.
