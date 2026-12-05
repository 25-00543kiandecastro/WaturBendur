package feature;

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
