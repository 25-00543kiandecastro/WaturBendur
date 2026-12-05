package feature;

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
