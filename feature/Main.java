
import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;

abstract class Person {
    private String name;
    private String contactNumber;
    private String address;

    public Person(String name, String contactNumber, String address) {
        this.name = name;
        this.contactNumber = contactNumber;
        this.address = address;
    }

    public String getName() { return name; }
    public String getContactNumber() { return contactNumber; }
    public String getAddress() { return address; }

    public void setName(String name) { this.name = name; }
    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }
    public void setAddress(String address) { this.address = address; }

    public abstract void displayDetails();
}

class Customer extends Person {
    private String customerID;
    private String accountNumber;
    private String meterNumber;

    public Customer(String customerID, String name,
                    String contactNumber, String address,
                    String accountNumber, String meterNumber) {
        super(name, contactNumber, address);
        this.customerID = customerID;
        this.accountNumber = accountNumber;
        this.meterNumber = meterNumber;
    }

    public String getCustomerID() { return customerID; }
    public String getAccountNumber() { return accountNumber; }
    public String getMeterNumber() { return meterNumber; }

    @Override
    public void displayDetails() {
        System.out.println("-----------------------------------");
        System.out.println("Customer ID: " + customerID);
        System.out.println("Name: " + getName());
        System.out.println("Contact: " + getContactNumber());
        System.out.println("Address: " + getAddress());
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Meter Number: " + meterNumber);
        System.out.println("-----------------------------------");
    }
}


class Administrator extends Person {
    private String adminID;
    private String username;
    private String password;

    public Administrator(String adminID, String name,
                         String contactNumber, String address,
                         String username, String password) {
        super(name, contactNumber, address);
        this.adminID = adminID;
        this.username = username;
        this.password = password;
    }

    public boolean login(String username, String password) {
        return this.username.equals(username)
                && this.password.equals(password);
    }

    @Override
    public void displayDetails() {
        System.out.println("Administrator ID: " + adminID);
        System.out.println("Administrator: " + getName());
    }
}

class WaterBill {
    public static final double RATE_PER_CUBIC_METER = 25.00;

    private String billID;
    private String customerID;
    private double previousReading;
    private double currentReading;
    private double consumption;
    private double amount;
    private double amountPaid;
    private String status;
    private String billingDate;

    public WaterBill(String billID, String customerID,
                     double previousReading,
                     double currentReading) {

        if (previousReading < 0 || currentReading < 0) {
            throw new IllegalArgumentException(
                    "Meter readings cannot be negative.");
        }

        if (currentReading < previousReading) {
            throw new IllegalArgumentException(
                    "Current reading cannot be lower than previous reading.");
        }

        this.billID = billID;
        this.customerID = customerID;
        this.previousReading = previousReading;
        this.currentReading = currentReading;

        this.consumption = currentReading - previousReading;
        this.amount = consumption * RATE_PER_CUBIC_METER;
        this.amountPaid = 0.0;

        updatePaymentStatus();

        this.billingDate = LocalDate.now().toString();
    }

    public void recordPayment(double payment) {
        if (payment <= 0) {
            throw new IllegalArgumentException(
                    "Payment must be greater than zero.");
        }

        if (payment > getBalance()) {
            throw new IllegalArgumentException(
                    "Payment exceeds the remaining balance.");
        }

        amountPaid += payment;
        updatePaymentStatus();
    }

    private void updatePaymentStatus() {
        if (amount <= 0 || amountPaid >= amount) {
            status = "Paid";
        } else if (amountPaid > 0) {
            status = "Partially Paid";
        } else {
            status = "Unpaid";
        }
    }

    public String getBillID() { return billID; }
    public String getCustomerID() { return customerID; }
    public double getAmount() { return amount; }
    public double getAmountPaid() { return amountPaid; }
    public double getBalance() {
        return Math.max(0.0, amount - amountPaid);
    }
    public String getStatus() { return status; }

    public void displayBill() {
        System.out.println("-----------------------------------");
        System.out.println("Bill ID: " + billID);
        System.out.println("Customer ID: " + customerID);
        System.out.println("Billing Date: " + billingDate);
        System.out.println("Previous Reading: " + previousReading);
        System.out.println("Current Reading: " + currentReading);
        System.out.println("Consumption: " + consumption + " cubic meters");

        System.out.printf("Rate: PHP %.2f per cubic meter%n",
                RATE_PER_CUBIC_METER);

        System.out.printf("Total Bill: PHP %.2f%n", amount);
        System.out.printf("Amount Paid: PHP %.2f%n", amountPaid);
        System.out.printf("Remaining Balance: PHP %.2f%n", getBalance());

        System.out.println("Payment Status: " + status);
        System.out.println("-----------------------------------");
    }
}


class Payment {
    private String paymentID;
    private String billID;
    private double amountPaid;
    private String paymentDate;

    public Payment(String paymentID, String billID,
                   double amountPaid) {
        this.paymentID = paymentID;
        this.billID = billID;
        this.amountPaid = amountPaid;
        this.paymentDate = LocalDate.now().toString();
    }

    public void displayPayment() {
        System.out.println("-----------------------------------");
        System.out.println("Payment ID: " + paymentID);
        System.out.println("Bill ID: " + billID);
        System.out.printf("Amount Paid: PHP %.2f%n", amountPaid);
        System.out.println("Payment Date: " + paymentDate);
        System.out.println("-----------------------------------");
    }
}


public class Main {

    private static final Scanner sc = new Scanner(System.in);

    private static final ArrayList<Customer> customers =
            new ArrayList<Customer>();

    private static final ArrayList<WaterBill> bills =
            new ArrayList<WaterBill>();

    private static final ArrayList<Payment> payments =
            new ArrayList<Payment>();

    private static int customerCounter = 1;
    private static int billCounter = 1;
    private static int paymentCounter = 1;


    private static String inputString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = sc.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Input cannot be empty.");
        }
    }

    private static int inputInt(String prompt) {
        while (true) {
            System.out.print(prompt);

            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double inputNonNegativeDouble(String prompt) {
        while (true) {
            System.out.print(prompt);

            try {
                double value = Double.parseDouble(sc.nextLine().trim());

                if (Double.isNaN(value) ||
                    Double.isInfinite(value) ||
                    value < 0) {

                    System.out.println(
                            "Enter a valid non-negative number.");
                } else {
                    return value;
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }


    private static Customer findCustomer(String id) {
        for (Customer c : customers) {
            if (c.getCustomerID().equalsIgnoreCase(id)) {
                return c;
            }
        }
        return null;
    }

    private static WaterBill findBill(String id) {
        for (WaterBill b : bills) {
            if (b.getBillID().equalsIgnoreCase(id)) {
                return b;
            }
        }
        return null;
    }


    private static void addCustomer() {
        System.out.println("\n=== REGISTER NEW CUSTOMER ===");

        String name = inputString("Customer Name: ");
        String contact = inputString("Contact Number: ");
        String address = inputString("Address: ");
        String account = inputString("Account Number: ");
        String meter = inputString("Meter Number: ");

        for (Customer c : customers) {
            if (c.getAccountNumber().equalsIgnoreCase(account) ||
                c.getMeterNumber().equalsIgnoreCase(meter)) {

                System.out.println(
                        "Account number or meter number already exists.");
                return;
            }
        }

        String id = String.format("C%03d", customerCounter++);

        customers.add(new Customer(
                id, name, contact, address, account, meter
        ));

        System.out.println("Customer registered successfully!");
        System.out.println("Customer ID: " + id);
    }


    private static void viewCustomers() {
        System.out.println("\n=== CUSTOMER ACCOUNTS ===");

        if (customers.isEmpty()) {
            System.out.println("No customer records available.");
            return;
        }

        for (Customer c : customers) {
            c.displayDetails();
        }
    }


    private static void searchCustomer() {
        String id = inputString("Enter Customer ID: ");

        Customer c = findCustomer(id);

        if (c == null) {
            System.out.println("Customer not found.");
        } else {
            c.displayDetails();
        }
    }


    private static void updateCustomer() {
        String id = inputString("Enter Customer ID: ");

        Customer c = findCustomer(id);

        if (c == null) {
            System.out.println("Customer not found.");
            return;
        }

        System.out.println("Press Enter to keep the current value.");

        System.out.print("New name (" + c.getName() + "): ");
        String name = sc.nextLine().trim();

        System.out.print("New contact (" + c.getContactNumber() + "): ");
        String contact = sc.nextLine().trim();

        System.out.print("New address (" + c.getAddress() + "): ");
        String address = sc.nextLine().trim();

        if (!name.isEmpty()) {
            c.setName(name);
        }

        if (!contact.isEmpty()) {
            c.setContactNumber(contact);
        }

        if (!address.isEmpty()) {
            c.setAddress(address);
        }

        System.out.println("Customer information updated.");
    }


    private static void deleteCustomer() {
        String id = inputString("Enter Customer ID: ");

        Customer c = findCustomer(id);

        if (c == null) {
            System.out.println("Customer not found.");
            return;
        }

        for (WaterBill b : bills) {
            if (b.getCustomerID().equalsIgnoreCase(id)) {
                System.out.println(
                        "Cannot delete: this customer has billing records.");
                return;
            }
        }

        customers.remove(c);

        System.out.println("Customer deleted successfully.");
    }


    private static void recordReading() {
        String id = inputString("Enter Customer ID: ");

        if (findCustomer(id) == null) {
            System.out.println("Customer not found.");
            return;
        }

        double previous = inputNonNegativeDouble(
                "Previous Meter Reading: ");

        double current = inputNonNegativeDouble(
                "Current Meter Reading: ");

        if (current < previous) {
            System.out.println(
                    "Current reading cannot be lower than previous reading.");
            return;
        }

        String billID = String.format("B%03d", billCounter++);

        WaterBill bill = new WaterBill(
                billID, id, previous, current
        );

        bills.add(bill);

        System.out.println("Meter reading recorded.");
        System.out.println("Bill ID: " + billID);

        bill.displayBill();
    }

    private static void calculateBill() {
        String id = inputString("Enter Bill ID: ");

        WaterBill b = findBill(id);

        if (b == null) {
            System.out.println("Bill not found.");
        } else {
            b.displayBill();
        }
    }

    private static void viewBills() {
        System.out.println("\n=== BILLING RECORDS ===");

        if (bills.isEmpty()) {
            System.out.println("No billing records available.");
            return;
        }

        for (WaterBill b : bills) {
            b.displayBill();
        }
    }

    private static void recordPayment() {
        String billID = inputString("Enter Bill ID: ");

        WaterBill b = findBill(billID);

        if (b == null) {
            System.out.println("Bill not found.");
            return;
        }

        b.displayBill();

        if (b.getBalance() <= 0) {
            System.out.println("This bill is already paid.");
            return;
        }

        double amount = inputNonNegativeDouble(
                "Payment Amount (PHP): ");

        try {
            b.recordPayment(amount);

            String paymentID =
                    String.format("P%03d", paymentCounter++);

            payments.add(new Payment(
                    paymentID, billID, amount
            ));

            System.out.println("Payment recorded successfully!");
            System.out.println("Payment ID: " + paymentID);

            b.displayBill();

        } catch (IllegalArgumentException e) {
            System.out.println("Payment error: " + e.getMessage());
        }
    }

    private static void viewPaymentStatus() {
        System.out.println("\n=== PAYMENT STATUS ===");

        if (bills.isEmpty()) {
            System.out.println("No billing records available.");
            return;
        }

        for (WaterBill b : bills) {
            System.out.println(
                    "Bill ID: " + b.getBillID()
                    + " | Customer ID: " + b.getCustomerID()
                    + " | Total: PHP " + String.format("%.2f", b.getAmount())
                    + " | Paid: PHP " + String.format("%.2f", b.getAmountPaid())
                    + " | Balance: PHP " + String.format("%.2f", b.getBalance())
                    + " | Status: " + b.getStatus()
            );
        }
    }

    private static void viewPayments() {
        System.out.println("\n=== PAYMENT RECORDS ===");

        if (payments.isEmpty()) {
            System.out.println("No payment records available.");
            return;
        }

        for (Payment p : payments) {
            p.displayPayment();
        }
    }

    private static void displayMenu() {
        System.out.println("\n========================================");
        System.out.println(" WATER BILLING AND ACCOUNT MANAGEMENT");
        System.out.println("========================================");

        System.out.println("1. Register New Customer");
        System.out.println("2. View Customer Accounts");
        System.out.println("3. Search Customer");
        System.out.println("4. Update Customer Information");
        System.out.println("5. Delete Customer Account");
        System.out.println("6. Record Water Meter Reading");
        System.out.println("7. Calculate Water Bill");
        System.out.println("8. View Billing Records");
        System.out.println("9. Record Customer Payment");
        System.out.println("10. View Payment Status");
        System.out.println("11. View Payment Records");
        System.out.println("12. Exit");

        System.out.println("========================================");
    }

    public static void main(String[] args) {

        Administrator admin = new Administrator(
                "A001",
                "System Administrator",
                "00000000000",
                "Water Billing Office",
                "admin",
                "1234"
        );

        System.out.println("=== WATER BILLING SYSTEM LOGIN ===");

        boolean loggedIn = false;

        for (int attempts = 3; attempts > 0; attempts--) {

            System.out.print("Username: ");
            String username = sc.nextLine();

            System.out.print("Password: ");
            String password = sc.nextLine();

            if (admin.login(username, password)) {
                loggedIn = true;
                break;
            }

            System.out.println(
                    "Incorrect login. Attempts remaining: "
                    + (attempts - 1)
            );
        }

        if (!loggedIn) {
            System.out.println(
                    "Maximum login attempts reached. Program closed.");
            sc.close();
            return;
        }

        System.out.println("Login successful!");

        int choice;

        do {
            displayMenu();

            choice = inputInt("Enter choice: ");

            switch (choice) {

                case 1:
                    addCustomer();
                    break;

                case 2:
                    viewCustomers();
                    break;

                case 3:
                    searchCustomer();
                    break;

                case 4:
                    updateCustomer();
                    break;

                case 5:
                    deleteCustomer();
                    break;

                case 6:
                    recordReading();
                    break;

                case 7:
                    calculateBill();
                    break;

                case 8:
                    viewBills();
                    break;

                case 9:
                    recordPayment();
                    break;

                case 10:
                    viewPaymentStatus();
                    break;

                case 11:
                    viewPayments();
                    break;

                case 12:
                    System.out.println(
                            "Thank you for using the Water Billing System.");
                    break;

                default:
                    System.out.println(
                            "Invalid menu choice. Please select 1-12.");
            }
        } while (choice != 12);
        sc.close();
    }
}
