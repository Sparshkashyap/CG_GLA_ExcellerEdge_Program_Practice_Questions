# BridgeLab Tranning Practice Questions

This repository contains my Java programming practice solutions as part of the **Capgemini ExcellerEdge / BridgeLabz Training Program**.

I am solving these questions to improve my programming fundamentals, logical thinking, and problem-solving skills using Java.

## 📚 Practice Questions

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

## 🛠️ Technologies Used

- Java
- Object-Oriented Programming Fundamentals
- Conditional Statements
- Switch Statements
- Arithmetic Operations
- Git and GitHub

## 📁 Project Structure

```text
BridgeLab_Practice_Questions/
│
├── AnnualIncomeTaxCalculator.java
├── FreightCalculator.java
├── NextDayCalculator.java
├── ClockAngleCalculator.java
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

**Step 3:** Compile the Java file you want to run.

```bash
javac AnnualIncomeTaxCalculator.java
```

**Step 4:** Execute the program.

```bash
java AnnualIncomeTaxCalculator
```

You can follow the same process for the other Java programs.

## 📌 Learning Goals

Through these practice questions, I am working on:

- Improving Java programming fundamentals.
- Understanding real-world problem statements.
- Applying conditional logic to solve problems.
- Developing step-by-step problem-solving approaches.
- Writing clean and readable Java code.
- Learning Git and GitHub for maintaining code and tracking progress.

## 👨‍💻 Author

**Sparsh Kashyap**

- GitHub: [Sparshkashyap](https://github.com/Sparshkashyap)
- LinkedIn: [SKCoder](https://www.linkedin.com/in/skcoder/)

---

*This repository will be updated regularly as I complete more programming practice questions during my training.*