package feature;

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
