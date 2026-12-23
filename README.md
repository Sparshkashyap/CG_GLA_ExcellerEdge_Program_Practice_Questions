# BridgeLabz Training Practice Questions

This repository contains my Java programming practice solutions completed as part of the **Capgemini ExcellerEdge / BridgeLabz Training Program**.

The repository is organized day-wise. Each Java file contains a practice problem and its solution. These exercises help me strengthen Java fundamentals, logical thinking, and problem-solving skills.

## Repository Contents

| Day | Topic | Programs |
|---|---|---:|
| Day 1 | Conditional Statements | 4 |
| Day 2 | Control Flow and Conditional Statements | 4 |
| Day 3 | Conditional and Number-Based Questions | 4 |
| Day 4 | Calculation and Problem-Solving Questions | 3 |
| Day 5 | Arrays and Matrix Operations | 4 |
| **Total** | | **19** |

---

## Day 1: Conditional Statements

### 1. Annual Personal Income Tax Progressive Slab Calculator
**File:** `IncomeTaxCalculator.java`

Calculates annual income tax using progressive tax slabs:
- First ₹3,00,000: 0%
- Next ₹4,00,000: 5%
- Next ₹5,00,000: 10%
- Income above ₹12,00,000: 15%
- Adds 4% health and education cess to the base tax.
- Calculates total tax and net take-home income.

### 2. Freight Cargo Multi-Zone Distance and Hazard Tariff
**File:** `FreightCalculator.java`

Calculates freight charges based on destination zone and shipment details:
- North (N): ₹12/kg
- South (S): ₹15/kg
- East (E): ₹18/kg
- West (W): ₹14/kg
- Adds a 10% heavy-load fee when weight exceeds 50 kg.
- Adds ₹500 for hazardous cargo.
- Applies a 1.25 multiplier for priority overnight delivery.

### 3. Calendar Next-Day Date Rollover Calculator
**File:** `NextDayCalculator.java`

Calculates the next calendar date from a given day, month, and year. Handles:
- Months with 30 and 31 days.
- Leap years and February's 28 or 29 days.
- Month changes and year rollover after December 31.

### 4. Clock Angle Between Hour and Minute Hands
**File:** `ClockAngleCalculator.java`

Calculates the smaller angle between the hour and minute hands of an analog clock:
- Minute hand movement: 6 degrees per minute.
- Hour hand movement: 30 degrees per hour and 0.5 degrees per minute.
- Returns the smaller angle between 0 and 180 degrees.

---

## Day 2: Control Flow and Conditional Statements

### 5. Three-Factor Loan Approval Risk Tier Screener
**File:** `LoanApprovalChecker.java`

Classifies a loan application using credit score, annual income, and debt-to-income percentage:
- Credit score below 600: Rejected.
- Score of 750 or above with debt ratio up to 40%: Prime Approval (9.0%).
- Score from 600 to 749, debt ratio up to 35%, and income of at least ₹4,00,000: Standard Approval (11.5%).
- Other combinations: Manual Review.

### 6. Quadratic Equation Roots Nature and Value Finder
**File:** `QuadraticEquationSolver.java`

Calculates the discriminant of a quadratic equation and identifies its roots:
- Discriminant greater than 0: Two distinct real roots.
- Discriminant equal to 0: One repeated real root.
- Discriminant less than 0: Complex roots, with no real roots.
- Checks that coefficient `a` is not zero.

### 7. Hotel Room Tariff With Season, Weekend & Breakfast Rules
**File:** `HotelRoomTariffCalculator.java`

Calculates a hotel bill using room type, season, weekend booking, breakfast, and number of nights:
- Standard (S): ₹2,500 per night.
- Deluxe (D): ₹4,000 per night.
- Suite (U): ₹7,000 per night.
- Peak season: 25% addition to the base rate.
- Weekend: ₹500 extra per night.
- Breakfast: ₹350 extra per night.

### 8. Warehouse Four-Corner Overlap Rectangle Checker
**File:** `RectangleOverlapChecker.java`

Checks whether two axis-aligned rectangular zones overlap and calculates their overlapping area:
- Calculates the overlapping width and height from the rectangle coordinates.
- An overlap exists only when both dimensions are greater than zero.
- Displays the overlap area, or zero when the rectangles do not overlap.

---

## Day 3: Conditional and Number-Based Questions

### 9. Smart Thermostat Seasonal Energy Mode Selector
**File:** `SmartThermostatCalculator.java`

Selects an air-conditioning mode based on the season and current room temperature.

**Summer (S):**
- Above 28°C: High Cool.
- 23°C to 28°C: Eco Cool.
- Below 23°C: Fan Only.

**Winter (W):**
- Below 16°C: High Heat.
- 16°C to 22°C: Eco Heat.
- Above 22°C: Fan Only.

### 10. Combined Access Rights Checker
**File:** `AccessRightsChecker.java`

Checks three permissions independently using numeric flags and the bitwise AND (`&`) operator:
- View = 1
- Edit = 2
- Delete = 4

### 11. University Ending Score & Honors Standing Converter
**File:** `UniversityScoreCalculator.java`

Accepts marks for three subjects and calculates the percentage, score out of 10, and academic standing:
- Any subject below 40: Fail.
- Score of 8.5 or above with every subject at least 50: First Division with Distinction.
- Score of 6.0 or above: First Division.
- Applies the remaining pass/fail conditions in the program.

### 12. Water Supply Meter Tiered Commercial Bill
**File:** `WaterBillCalculator.java`

Calculates a commercial water bill using progressive usage slabs:
- First 20 kL: ₹15 per kL.
- Next 30 kL: ₹28 per kL.
- Above 50 kL: ₹42 per kL.
- Usage below 15 kL: ₹100 rebate.
- Usage above 60 kL: 12% levy on the usage charge.

---

## Day 4: Calculation and Problem-Solving Questions

### 13. Exact Change Coin & Note Minimum Breakdown
**File:** `ChangeCalculator.java`

Calculates the change returned after a purchase using Indian currency denominations:
- ₹500, ₹200, ₹100, ₹50, ₹20, ₹10, ₹5, ₹2, and ₹1.
- Uses the largest denominations first to calculate the minimum number of notes and coins.
- Handles cases where the amount paid is less than the fare.

### 14. Train Arrival 24-Hour Time Addition With Day Wrap
**File:** `TrainArrivalCalculator.java`

Calculates a train's arrival time using departure hour, departure minute, and journey duration:
- Converts the departure time into total minutes.
- Adds the journey duration.
- Calculates the number of days crossed.
- Displays the arrival time in `HH:MM` format.

### 15. Parcel Delivery Priority Lane Score Assigner
**File:** `ParcelPriorityCalculator.java`

Calculates a parcel priority score using delivery conditions:
- Fragile: +40 points.
- Perishable: +50 points.
- Express: +30 points.
- Distance above 200 km: +20 points.
- Assigns a priority tier based on the final score.

---

## Day 5: Arrays and Matrix Operations

### 1. Spiral Clockwise 3x3 Warehouse Shelf Walk
**File:** `SpiralMatrixTraversal.java`

Traverses a 3x3 matrix in clockwise inward spiral order:
- Moves across the top row, down the right column, across the bottom row in reverse, and up the left column.
- Shrinks the matrix boundaries after each traversal.
- Prints each cell once in spiral order.

### 2. Grid 90-Degree Clockwise Floor Plan Rotator
**File:** `MatrixRotation.java`

Rotates a 3x3 matrix 90 degrees clockwise in place:
- Transposes the matrix across its main diagonal.
- Reverses each row from left to right.
- Prints the rotated matrix.

### 3. Terrain Map Saddle-Point Lookout Spotter
**File:** `SaddlePointFinder.java`

Searches a 3x3 elevation matrix for a saddle point:
- Finds the minimum value in each row.
- Checks whether that value is also the maximum in its column.
- Prints the value and its 1-based row and column position.

### 4. Number Triangle Pascal Rows Builder (5 Rows)
**File:** `PascalsTriangle.java`

Generates and prints the first five rows of Pascal's triangle:
- Every row starts and ends with 1.
- Each inner value is the sum of the two values directly above it.

---

## Technologies and Concepts

- Java
- `Scanner` for user input
- Conditional statements (`if-else`)
- `switch` statements
- Loops and nested loops
- Arithmetic and mathematical operations
- Bitwise operators
- Date and time calculations
- Arrays and two-dimensional arrays
- Matrix traversal and rotation
- Basic problem-solving and logical thinking
- Git and GitHub

---

## Project Structure

```text
CG_GLA_ExcellerEdge_Program_Practice_Questions/
│
├── Day-01-Conditional-Statements/
│   ├── ClockAngleCalculator.java
│   ├── FreightCalculator.java
│   ├── IncomeTaxCalculator.java
│   └── NextDayCalculator.java
│
├── Day-02-Control-Flow-and-Conditional-Statements/
│   ├── HotelRoomTariffCalculator.java
│   ├── LoanApprovalChecker.java
│   ├── QuadraticEquationSolver.java
│   └── RectangleOverlapChecker.java
│
├── Day-03-Conditional-and-based-Questions/
│   ├── AccessRightsChecker.java
│   ├── SmartThermostatCalculator.java
│   ├── UniversityScoreCalculator.java
│   └── WaterBillCalculator.java
│
├── Day-04-Conditionls/
│   ├── ChangeCalculator.java
│   ├── ParcelPriorityCalculator.java
│   └── TrainArrivalCalculator.java
│
├── Day-05/
│   ├── MatrixRotation.java
│   ├── PascalsTriangle.java
│   ├── SaddlePointFinder.java
│   └── SpiralMatrixTraversal.java
│
└── README.md
```

*The folder names above match the uploaded repository. They can be renamed later, but the README should be updated if the folders are changed.*

---

## How to Run a Java Program

1. Clone the repository:

```bash
git clone https://github.com/Sparshkashyap/CG_GLA_ExcellerEdge_Program_Practice_Questions.git
```

2. Open the repository folder:

```bash
cd CG_GLA_ExcellerEdge_Program_Practice_Questions
```

3. Move into the folder containing the program. For example:

```bash
cd Day-05
```

4. Compile the Java file:

```bash
javac SpiralMatrixTraversal.java
```

5. Run the compiled class:

```bash
java SpiralMatrixTraversal
```

To run another program, use its corresponding `.java` filename and class name.

---

## Learning Goals

Through these practice questions, I aim to:

- Strengthen my Java programming fundamentals.
- Improve logical thinking and problem-solving skills.
- Understand and apply conditional statements and control flow.
- Practice calculations involving dates, time, and numerical conditions.
- Work with arrays and two-dimensional matrices.
- Write readable, organized, and maintainable Java programs.
- Use Git and GitHub to track and manage my practice work.

---

## Author

**Sparsh Kashyap**

- GitHub: [Sparshkashyap](https://github.com/Sparshkashyap)
- LinkedIn: [SKCoder](https://www.linkedin.com/in/skcoder/)

---

*This repository will be updated as I complete more programming practice questions during the training.*
