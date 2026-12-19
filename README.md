# BridgeLabz Training Practice Questions

This repository contains my Java programming practice solutions as part of the **Capgemini ExcellerEdge / BridgeLabz Training Program**.

I am solving these questions to improve my programming fundamentals, logical thinking, and problem-solving skills using Java.

## 📚 Practice Questions

# Day 1: Conditional Statements

### 1. Annual Personal Income Tax Progressive Slab Calculator

**Description:**

A Java program to calculate annual income tax based on four progressive tax slabs.

**Requirements:**
- Income up to ₹3,00,000: 0% tax.
- Income from ₹3,00,001 to ₹7,00,000: 5% tax.
- Income from ₹7,00,001 to ₹12,00,000: 10% tax.
- Income above ₹12,00,000: 15% tax.
- Add 4% health and education cess to the base tax.
- Calculate total tax and net take-home income.

**Sample Input:**
```text
Annual Taxable Income: Rs 1400000.00
```

**Expected Output:**
```text
Base Tax       : Rs 100000.00
Cess (4%)      : Rs 4000.00
Total Tax      : Rs 104000.00
Net Take-Home  : Rs 1296000.00
```

**Java File:** `AnnualIncomeTaxCalculator.java`

---

### 2. Freight Cargo Multi-Zone Distance and Hazard Tariff

**Description:**

A Java program to calculate cargo transportation charges based on destination zone, shipment weight, hazardous material, and priority delivery.

**Requirements:**
- North (N): ₹12 per kg.
- South (S): ₹15 per kg.
- East (E): ₹18 per kg.
- West (W): ₹14 per kg.
- Add a 10% heavy-load fee if weight exceeds 50 kg.
- Add ₹500 safety charges for hazardous cargo.
- Apply a 1.25 multiplier for priority overnight delivery.

**Sample Input:**
```text
Zone: E
Weight: 60 kg
Hazardous: Yes
Priority: Yes
```

**Expected Output:**
```text
Zone Base Charge  : Rs 1080.00
Heavy Fee (10%)   : Rs 108.00
Hazard Escort Fee : Rs 500.00
Priority Total    : Rs 2110.00
```

**Java File:** `FreightCalculator.java`

---

### 3. Calendar Next-Day Date Rollover Calculator

**Description:**

A Java program to calculate the next calendar date by considering the number of days in each month, leap years, and year changes.

**Requirements:**
- Handle months having 30 and 31 days.
- Check leap years for February.
- Handle February with 28 or 29 days.
- Move to the next month when the current month ends.
- Move to the next year after December 31.

**Sample Input:**
```text
Current Date: 28-02-2024
```

**Expected Output:**
```text
Next Date: 29-02-2024
```

**Java File:** `NextDayCalculator.java`

---

### 4. Clock Angle Between Hour and Minute Hands

**Description:**

A Java program to calculate the smaller angle between the hour hand and minute hand of an analog clock.

**Requirements:**
- Minute hand moves 6 degrees per minute.
- Hour hand moves 30 degrees per hour.
- Hour hand also moves 0.5 degrees per minute.
- Calculate the absolute difference between both hand positions.
- Return the smaller angle between 0 and 180 degrees.

**Sample Input:**
```text
Time: 3:30
```

**Expected Output:**
```text
Smaller Hand Angle at 3:30 -> 75.0 degrees
```

**Java File:** `ClockAngleCalculator.java`

---

# Day 2: Control Flow and Conditional Statements

### 5. Three-Factor Loan Approval Risk Tier Screener

**Description:**

A Java program to classify loan applications based on credit score, annual income, and monthly debt-to-income ratio.

**Requirements:**
- Credit score below 600: Rejected.
- Credit score 750 or above with debt ratio up to 40%: Prime Approval (9.0%).
- Credit score between 600 and 749 with debt ratio up to 35% and income of at least ₹4,00,000: Standard Approval (11.5%).
- All other combinations: Manual Review.
- Follow the priority order of loan screening rules.

**Sample Input:**
```text
Credit Score: 780
Annual Income: 900000
Debt Ratio: 32
```

**Expected Output:**
```text
Loan Decision: Approved (Prime 9.0%)
```

**Java File:** `LoanApprovalChecker.java`

---

### 6. Quadratic Equation Roots Nature and Value Finder

**Description:**

A Java program to calculate the discriminant of a quadratic equation and determine the nature and values of its roots.

**Requirements:**
- Calculate the discriminant using the given coefficients.
- If D is greater than 0, calculate two distinct real roots.
- If D equals 0, calculate one repeated real root.
- If D is less than 0, display Complex (No Real Roots).
- Display the discriminant and real roots up to two decimal places.
- Ensure that coefficient `a` is not zero.

**Sample Input:**
```text
Coefficients: a = 1, b = -5, c = 6
```

**Expected Output:**
```text
Discriminant: 1.00 | Nature: Two Real Roots
Root 1: 3.00 | Root 2: 2.00
```

**Java File:** `QuadraticEquationSolver.java`

---

### 7. Hotel Room Tariff With Season, Weekend & Breakfast Rules

**Description:**

A Java program to calculate hotel room charges based on room type, season, weekend booking, breakfast, and number of nights.

**Requirements:**
- Standard (S): ₹2,500 per night.
- Deluxe (D): ₹4,000 per night.
- Suite (U): ₹7,000 per night.
- Add 25% to the base rate during peak season.
- Add ₹500 per night for weekend bookings.
- Add ₹350 per night for breakfast.
- Calculate the final bill based on the total number of nights.

**Sample Input:**
```text
Room: D
Nights: 3
Peak Season: Yes
Weekend: Yes
Breakfast: Yes
```

**Expected Output:**
```text
Nightly Rate : Rs 5850.00
3-Night Total: Rs 17550.00
```

**Java File:** `HotelRoomTariffCalculator.java`

---

### 8. Warehouse Four-Corner Overlap Rectangle Checker

**Description:**

A Java program to determine whether two rectangular areas overlap and calculate their overlapping area.

**Requirements:**
- Accept coordinates of two rectangles.
- Calculate overlapping width and height.
- Check whether both width and height are greater than zero.
- Display whether the rectangles overlap.
- Calculate the overlapping area in square meters.
- Display zero area if the rectangles do not overlap.

**Sample Input:**
```text
Zone 1: 0 0 5 5
Zone 2: 3 3 8 8
```

**Expected Output:**
```text
Zones Overlap: Yes | Overlap Area: 4.0 sq.m
```

**Java File:** `RectangleOverlapChecker.java`

---

## 🛠️ Technologies Used

- Java
- Object-Oriented Programming Fundamentals
- Conditional Statements (if-else)
- Switch Statements
- Nested Conditional Statements
- Arithmetic Operations
- Mathematical Functions
- Scanner Class
- Git and GitHub

## 📁 Project Structure

```text
BridgeLab_Practice_Questions/
│
├── Day-01-Conditional-Statements/
│   ├── AnnualIncomeTaxCalculator.java
│   ├── FreightCalculator.java
│   ├── NextDayCalculator.java
│   └── ClockAngleCalculator.java
│
├── Day-02-Control-Flow-and-Conditional-Statements/
│   ├── LoanApprovalChecker.java
│   ├── QuadraticEquationSolver.java
│   ├── HotelRoomTariffCalculator.java
│   └── RectangleOverlapChecker.java
│
└── README.md
```

## ▶️ How to Run the Programs

**Step 1:** Clone the repository.

```bash
git clone https://github.com/Sparshkashyap/CG_GLA_ExcellerEdge_Program_Practice_Questions.git
```

**Step 2:** Open the project folder.

```bash
cd CG_GLA_ExcellerEdge_Program_Practice_Questions
```

**Step 3:** Open the required day folder.

```bash
cd Day-02-Control-Flow-and-Conditional-Statements
```

**Step 4:** Compile the Java file.

```bash
javac LoanApprovalChecker.java
```

**Step 5:** Execute the program.

```bash
java LoanApprovalChecker
```

Follow the same process to run the other Java programs.

## 📌 Learning Goals

Through these practice questions, I am working on:

- Improving Java programming fundamentals.
- Understanding real-world problem statements.
- Applying conditional logic to solve problems.
- Understanding different control flow structures.
- Developing step-by-step problem-solving approaches.
- Writing clean and readable Java code.
- Learning Git and GitHub for maintaining code and tracking progress.

## 👨‍💻 Author

**Sparsh Kashyap**

- GitHub: [Sparshkashyap](https://github.com/Sparshkashyap)
- LinkedIn: [SKCoder](https://www.linkedin.com/in/skcoder/)

---

*This repository will be updated regularly as I complete more programming practice questions during my training.*
