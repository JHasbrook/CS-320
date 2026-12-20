import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

public class ContactTest {
    private Contact validContact() {
        return new Contact("123", "Alex", "Smith", "9375551234", "123 Main St");
    }

    @Test
    void storesContactId() {
        assertEquals("123", validContact().getContactId());
    }

    @Test
    void acceptsBoundaryContactId() {
        assertEquals("1234567890", new Contact("1234567890", "Alex", "Smith", "9375551234", "123 Main St").getContactId());
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"12345678901"})
    void rejectsInvalidContactId(String value) {
        assertThrows(IllegalArgumentException.class, () -> new Contact(value, "Alex", "Smith", "9375551234", "123 Main St"));
    }

    @Test
    void storesFirstName() {
        assertEquals("Alex", validContact().getFirstName());
    }

    @Test
    void acceptsBoundaryFirstName() {
        assertEquals("1234567890", new Contact("123", "1234567890", "Smith", "9375551234", "123 Main St").getFirstName());
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"12345678901"})
    void rejectsInvalidFirstName(String value) {
        assertThrows(IllegalArgumentException.class, () -> new Contact("123", value, "Smith", "9375551234", "123 Main St"));
    }

    @Test
    void updatesFirstName() {
        Contact contact = validContact();
        contact.setFirstName("1234567890");
        assertEquals("1234567890", contact.getFirstName());
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"12345678901"})
    void rejectsInvalidFirstNameUpdate(String value) {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(value));
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"12345678901"})
    void preservesFirstNameAfterRejectedUpdate(String value) {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(value));
        assertEquals("Alex", contact.getFirstName());
    }

    @Test
    void storesLastName() {
        assertEquals("Smith", validContact().getLastName());
    }

    @Test
    void acceptsBoundaryLastName() {
        assertEquals("1234567890", new Contact("123", "Alex", "1234567890", "9375551234", "123 Main St").getLastName());
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"12345678901"})
    void rejectsInvalidLastName(String value) {
        assertThrows(IllegalArgumentException.class, () -> new Contact("123", "Alex", value, "9375551234", "123 Main St"));
    }

    @Test
    void updatesLastName() {
        Contact contact = validContact();
        contact.setLastName("1234567890");
        assertEquals("1234567890", contact.getLastName());
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"12345678901"})
    void rejectsInvalidLastNameUpdate(String value) {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName(value));
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"12345678901"})
    void preservesLastNameAfterRejectedUpdate(String value) {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName(value));
        assertEquals("Smith", contact.getLastName());
    }

    @Test
    void storesPhone() {
        assertEquals("9375551234", validContact().getPhone());
    }

    @Test
    void acceptsBoundaryPhone() {
        assertEquals("0123456789", new Contact("123", "Alex", "Smith", "0123456789", "123 Main St").getPhone());
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"123456789", "12345678901", "12345abc90", "123-456-7890", ""})
    void rejectsInvalidPhone(String value) {
        assertThrows(IllegalArgumentException.class, () -> new Contact("123", "Alex", "Smith", value, "123 Main St"));
    }

    @Test
    void updatesPhone() {
        Contact contact = validContact();
        contact.setPhone("0123456789");
        assertEquals("0123456789", contact.getPhone());
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"123456789", "12345678901", "12345abc90", "123-456-7890", ""})
    void rejectsInvalidPhoneUpdate(String value) {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone(value));
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"123456789", "12345678901", "12345abc90", "123-456-7890", ""})
    void preservesPhoneAfterRejectedUpdate(String value) {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone(value));
        assertEquals("9375551234", contact.getPhone());
    }

    @Test
    void storesAddress() {
        assertEquals("123 Main St", validContact().getAddress());
    }

    @Test
    void acceptsBoundaryAddress() {
        assertEquals("123456789012345678901234567890", new Contact("123", "Alex", "Smith", "9375551234", "123456789012345678901234567890").getAddress());
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"1234567890123456789012345678901"})
    void rejectsInvalidAddress(String value) {
        assertThrows(IllegalArgumentException.class, () -> new Contact("123", "Alex", "Smith", "9375551234", value));
    }

    @Test
    void updatesAddress() {
        Contact contact = validContact();
        contact.setAddress("123456789012345678901234567890");
        assertEquals("123456789012345678901234567890", contact.getAddress());
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"1234567890123456789012345678901"})
    void rejectsInvalidAddressUpdate(String value) {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(value));
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"1234567890123456789012345678901"})
    void preservesAddressAfterRejectedUpdate(String value) {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(value));
        assertEquals("123 Main St", contact.getAddress());
    }

    @Test
    void contactIdCannotBeUpdated() {
        assertThrows(NoSuchMethodException.class, () -> Contact.class.getMethod("setContactId", String.class));
    }

}