import java.util.regex.Pattern;

public class Contact {
    private static final Pattern PHONE_PATTERN = Pattern.compile("[0-9]{10}");
    private final String contactId;
    private String firstName;
    private String lastName;
    private String phone;
    private String address;

    public Contact(String contactId, String firstName, String lastName, String phone, String address) {
        validateText(contactId, 10, "Contact ID");
        this.contactId = contactId;
        setFirstName(firstName);
        setLastName(lastName);
        setPhone(phone);
        setAddress(address);
    }

    private static void validateText(String value, int maxLength, String field) {
        if (value == null || value.length() > maxLength) {
            throw new IllegalArgumentException(field + " must not be null or exceed " + maxLength + " characters");
        }
    }

    public String getContactId() { return contactId; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }

    public void setFirstName(String firstName) {
        validateText(firstName, 10, "First name");
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        validateText(lastName, 10, "Last name");
        this.lastName = lastName;
    }

    public void setPhone(String phone) {
        if (phone == null || !PHONE_PATTERN.matcher(phone).matches()) {
            throw new IllegalArgumentException("Phone must contain exactly 10 digits");
        }
        this.phone = phone;
    }

    public void setAddress(String address) {
        validateText(address, 30, "Address");
        this.address = address;
    }
}
