
<div align="center">

# Water Billing and Account Management System

### A Java-Based Water Billing and Customer Account Management Application

**OOP101 – Object-Oriented Programming**  
Information Technology Department · First Semester, AY 2026–2027  
Section **IT-2113** · Team No. **4**

</div>

---

## Table of Contents

- [Project Background](#project-background)
- [Objectives](#objectives)
- [Target Users](#target-users)
- [Features](#features)
- [OOP Concepts Applied](#oop-concepts-applied)
- [Proposed Classes](#proposed-classes)
- [Program Flow](#program-flow)
- [Getting Started](#getting-started)
- [Development Schedule](#development-schedule)
- [Expected Output](#expected-output)
- [Project Limitations](#project-limitations)
- [Team and Responsibilities](#team-and-responsibilities)
- [Repository Information](#repository-information)
- [Approval](#approval)

---

## Project Background

Managing water bills and customer information manually can be time-consuming, especially when dealing with multiple customers and their monthly water consumption. Manual recording may also lead to calculation errors, misplaced records, and difficulties in tracking unpaid bills and customer payments.

The proposed **Water Billing and Account Management System** aims to provide a simple computerized solution for managing customer accounts and water billing records. The system will allow users to register customers, record monthly water meter readings, calculate water bills based on consumption, and monitor payment statuses.

Through this application, water billing transactions can become more organized and easier to manage. It will also help reduce manual calculations and make customer records more accessible.

---

## Objectives

### General Objective

To develop a Java-based application that manages customer accounts, records water consumption, calculates monthly water bills, and monitors payment records.

### Specific Objectives

The project aims to:

- Register and manage customer account information.
- Record the previous and current water meter readings of each customer.
- Calculate water consumption by subtracting the previous reading from the current reading.
- Calculate the corresponding monthly water bill using the configured billing rate.
- Record customer payments and update payment statuses.
- Allow administrators to search and manage customer billing records.

---

## Target Users

| Target User | How They Will Use the System |
|---|---|
| **Water Service Administrators** | Manage customer accounts, record meter readings, calculate bills, and update payment records. |
| **Water Customers** | Have their account information, water consumption, billing details, and payment records managed by the system. |

---

## Features

| Feature | Description |
|---|---|
| **Customer Registration** | Allows the administrator to add new customer information. |
| **Customer Account Management** | Allows the administrator to view, update, search, and delete customer records. |
| **Water Meter Reading** | Records the previous and current meter readings of each customer. |
| **Automatic Bill Calculation** | Calculates water consumption and the corresponding monthly bill using the configured billing rate. |
| **Billing Records** | Stores and displays customer billing information. |
| **Payment Recording** | Allows the administrator to enter the amount paid by a customer. |
| **Payment Status Monitoring** | Displays whether a bill is paid, partially paid, or unpaid. |
| **Customer Search** | Allows the administrator to find customer accounts using their customer ID or name. |

---

## OOP Concepts Applied

| OOP Concept | How It Is Used |
|---|---|
| **Classes and Objects** | Creates classes such as `Person`, `Customer`, `Administrator`, `WaterBill`, and `Payment` to organize the system's information and functions. |
| **Methods** | Performs operations such as registering customers, calculating water bills, recording payments, and displaying records. |
| **Encapsulation** | Uses private attributes and getter/setter methods to protect customer information and billing records. |
| **Inheritance** | Uses a parent class named `Person`, which is inherited by `Customer` and `Administrator`. |
| **Polymorphism** | Uses method overriding so `Customer` and `Administrator` can have their own versions of the `displayDetails()` method. |
| **Abstraction** | Uses an abstract `Person` class to provide common attributes and methods for `Customer` and `Administrator`. |
| **Exception Handling** | Handles invalid inputs, such as incorrect meter readings and invalid payment amounts, to prevent program errors. |
| **Arrays / Data Handling** | Uses `ArrayList` to store and manage multiple customer accounts, billing records, and payment information. |

---

## Proposed Classes

| Class | Purpose | Main Attributes | Main Methods |
|---|---|---|---|
| `Person` | Parent class for people in the system. | `name`, `contactNumber`, `address` | `displayDetails()` |
| `Customer` | Stores customer account information. | `customerID`, `accountNumber`, `meterNumber` | `addCustomer()`, `updateCustomer()` |
| `Administrator` | Represents the staff managing the system. | `adminID`, `username`, `password` | `manageAccounts()`, `displayDetails()` |
| `WaterBill` | Calculates and stores monthly water bills. | `billID`, `customerID`, `previousReading`, `currentReading`, `amount`, `status` | `calculateConsumption()`, `calculateBill()`, `displayBill()` |
| `Payment` | Stores customer payment information. | `paymentID`, `billID`, `amountPaid`, `paymentDate` | `recordPayment()`, `updatePaymentStatus()` |
| `WaterBillingSystem` | Controls the main operations of the application. | `customers[]`, `bills[]`, `payments[]` | `displayMenu()`, `searchCustomer()`, `manageRecords()` |

---

## Program Flow

The application begins by displaying the main menu. The administrator or authorized staff member can select the desired operation and enter the required information.

### Program Flow:

1. Start the application.
2. Display the Water Billing and Account Management System main menu.
3. Select an operation:
   - Register New Customer
   - View Customer Accounts
   - Search Customer
   - Update Customer Information
   - Delete Customer Account
   - Record Water Meter Reading
   - Calculate Water Bill
   - View Billing Records
   - Record Customer Payment
   - View Payment Status
   - Exit
4. Enter the required customer or billing information.
5. Validate the entered information.
6. Calculate water consumption by subtracting the previous meter reading from the current meter reading.
7. Calculate the corresponding water bill using the configured billing rate.
8. Save and display the billing or payment record.
9. Return to the main menu.
10. End the application when the user selects Exit.

---

## Getting Started

### Prerequisites

- Java Development Kit (JDK) installed.
- Java compiler and runtime (`javac` and `java`).
- Any Java-compatible IDE or text editor, such as VS Code, IntelliJ IDEA, or Eclipse.

### Run the Application

After creating and saving the Java source files in the project folder, compile and run the main class.

```bash
# 1. Compile the Java source files
javac *.java

# 2. Run the main class
java WaterBillingSystem
```

**Note:** The main class name and commands should match the actual Java implementation.

---

## Development Schedule

| Week | Activity | Expected Output |
|---|---|---|
| Week 1 | Planning and requirements | Project proposal |
| Week 2 | System and class design | Class / UML diagram |
| Week 3 | Initial coding | Basic classes |
| Week 4 | Feature development | Working features |
| Week 5 | OOP implementation | Completed OOP features |
| Week 6 | Testing and debugging | Tested application |
| Week 7 | Documentation and presentation | Final project |

---

## Expected Output

The team expects to produce a functional Java-based **Water Billing and Account Management System** that can manage customer accounts, record monthly water consumption, calculate water bills, and monitor customer payment records.

The application will provide a simple and organized menu that allows users to perform basic water billing operations. It will help make customer information and billing transactions easier to manage while reducing manual calculations and recording errors.

The completed application will also demonstrate the appropriate use of Java and object-oriented programming concepts, including classes and objects, methods, encapsulation, inheritance, polymorphism, abstraction, exception handling, and arrays.

---

## Project Limitations

The proposed system will have the following limitations:

1. The application will focus only on basic water billing and customer account management.
2. It will not support online customer registration or account access.
3. It will not include online payment transactions or payment gateway integration.
4. It will not automatically read water meters or connect to physical water meter devices.
5. Water meter readings must be entered manually by the administrator.
6. The billing calculation will depend on the water rates configured in the system.
7. The system will not support multiple water service providers or branches.
8. Customer and billing records will be stored locally using basic Java data handling.
9. The application will not include advanced financial reporting or accounting features.

---

## Team and Responsibilities

| Member | SR Code | GitHub Username | Assigned Tasks |
|---|---|---|---|
| **De Castro, Kian Arthran S.** | 25-00543 | `25-00543kiandecastro` | Develop customer registration, customer account management, water meter reading, and automatic bill calculation features. |
| **Pitogo, Jenelle E.** | 25-02476 | `Jenellepitogoooenriii` | Develop payment recording, payment status monitoring, main menu, class integration, system testing, and project documentation. |

**All members:** Documentation and project-related collaboration.

---

## Repository Information

The repository will contain the source code, README, documentation, UML / class diagram, screenshots, and other required project files.

- **Repository Name:** To be provided
- **Repository Link:** To be provided

---

## Approval

**Prepared by:**

| Name | Signature |
|---|---|
| De Castro, Kian Arthran S. | |
| Pitogo, Jenelle E. | |

**Project Status:**

- [ ] Approved
- [ ] Approved with Revisions
- [ ] Revise and Resubmit

**Approved by:**

**Mr. JURIEL U. COMIA**  
Instructor, OOP101  
Date Signed: _________________

---

<div align="center">
<sub>OOP101 – Object-Oriented Programming · Information Technology Department · First Semester, AY 2026–2027</sub>
</div>
