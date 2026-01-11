public class JournalEntry {
    private String lastName;
    private String firstName;
    private String birthDate;
    private String phone;
    private String address;
    
    public JournalEntry(String lastName, String firstName, String birthDate, String phone,
            String street, String house, String apartment) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.birthDate = birthDate;
        this.phone = phone;
        this.address = "street: " + street + ", house: " + house + ", apartment: " + apartment;
    }

    @Override
    public String toString() {
        return "Student: " + lastName + " " + firstName +
                ", Birth Date: " + birthDate +
                ", Phone: " + phone +
                ", Address: " + address;
    }
}
