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

# Day 3: Arrays and Matrix Operations

### 1. Spiral Clockwise 3x3 Warehouse Shelf Walk

**Description:**

Inside a 3-by-3 square shelf grid (`[[1,2,3],[4,5,6],[7,8,9]]`), inventory drone Zippy inspects every bin strictly along a clockwise inward spiral.

Track top, bottom, left, and right boundaries narrowing inward until every cell has been visited once.

**Requirements:**
- Sweep the top row from left to right.
- Sweep the right column from top to bottom.
- Sweep the bottom row from right to left.
- Sweep the left column from bottom to top.
- Shrink the boundaries after each traversal.
- Print all 9 visited bin numbers in spiral order.

**Sample Input:**
```text
3x3 Grid: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
```

**Expected Output:**
```text
Spiral Order: [1, 2, 3, 6, 9, 8, 7, 4, 5]
```

**Java File:** `SpiralMatrixTraversal.java`

---

### 2. Grid 90-Degree Clockwise Floor Plan Rotator

**Description:**

Architect Diya rotates a 3-by-3 floor-plan grid (`[[1,2,3],[4,5,6],[7,8,9]]`) exactly 90 degrees clockwise so the top entrance faces right instead.

Swap row and column positions, then reverse every row left-to-right to achieve a 90-degree clockwise rotation in place.

**Requirements:**
- First flip the matrix across its main diagonal (transpose).
- Then reverse every row from left to right.
- Perform the rotation in place.
- Display all 3 rotated rows.

**Sample Input:**
```text
Original: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
```

**Expected Output:**
```text
Rotated 90 Clockwise:
[7, 4, 1]
[8, 5, 2]
[9, 6, 3]
```

**Java File:** `MatrixRotation.java`

---

### 3. Terrain Map Saddle-Point Lookout Spotter

**Description:**

Hiker Arjun searches a 3-by-3 elevation grid (`[[3,7,8],[9,11,13],[15,16,17]]`) for a special saddle lookout, a point that is strictly the lowest elevation in its own row and simultaneously the highest elevation in its own column.

Check each row's minimum value and verify whether that exact cell is also the maximum in its column.

**Requirements:**
- Find the minimum value in each row.
- Verify whether that value is the maximum in its column.
- The cell must satisfy both conditions.
- Print the saddle point value and its 1-based row and column position.

**Sample Input:**
```text
Grid: [[3, 7, 8], [9, 11, 13], [15, 16, 17]]
```

**Expected Output:**
```text
Saddle Point: 15 at (Row 3, Col 1)
```

**Java File:** `SaddlePointFinder.java`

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
- Arrays and 2D Arrays
- Matrix Traversal and Rotation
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
├── Day-03-Arrays-and-Matrix-Operations/
│   ├── SpiralMatrixTraversal.java
│   ├── MatrixRotation.java
│   └── SaddlePointFinder.java
│
└── README.md
```

## ▶️ How to Run the Programs

**Step 1: Clone the repository.**

```bash
git clone https://github.com/Sparshkashyap/CG_GLA_ExcellerEdge_Program_Practice_Questions.git
```

**Step 2: Open the project folder.**

```bash
cd CG_GLA_ExcellerEdge_Program_Practice_Questions
```

**Step 3: Open the required day folder.**

```bash
cd Day-03-Arrays-and-Matrix-Operations
```

**Step 4: Compile the Java file.**

```bash
javac SpiralMatrixTraversal.java
```

**Step 5: Execute the program.**

```bash
java SpiralMatrixTraversal
```

Follow the same process to run the other Java programs. Replace the filename and class name with the program you want to execute.

## 📌 Learning Goals

Through these practice questions, I am working on:

- Improving Java programming fundamentals.
- Understanding real-world problem statements.
- Applying conditional logic to solve problems.
- Understanding different control flow structures.
- Learning arrays and two-dimensional arrays.
- Practicing matrix traversal and rotation.
- Developing step-by-step problem-solving approaches.
- Writing clean and readable Java code.
- Learning Git and GitHub for maintaining code and tracking progress.

## 👨‍💻 Author

**Sparsh Kashyap**

- GitHub: [Sparshkashyap](https://github.com/Sparshkashyap)
- LinkedIn: [SKCoder](https://www.linkedin.com/in/skcoder/)

---

*This repository will be updated regularly as I complete more programming practice questions during my training.*
