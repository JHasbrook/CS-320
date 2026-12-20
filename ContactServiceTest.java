import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {
    private ContactService service;

    @BeforeEach
    void setUp() {
        service = new ContactService();
        service.addContact(new Contact("1", "Alex", "Smith", "9375551234", "Home"));
    }

    @Test
    void addsContact() {
        service.addContact(new Contact("2", "Jamie", "Jones", "9375555678", "Work"));
        assertEquals("Jamie", service.getContact("2").getFirstName());
    }

    @Test
    void rejectsDuplicateId() {
        assertThrows(IllegalArgumentException.class,
                () -> service.addContact(new Contact("1", "Jamie", "Jones", "9375555678", "Work")));
    }

    @Test
    void preservesOriginalContactAfterDuplicate() {
        assertThrows(IllegalArgumentException.class,
                () -> service.addContact(new Contact("1", "Jamie", "Jones", "9375555678", "Work")));
        assertEquals("Alex", service.getContact("1").getFirstName());
    }

    @Test
    void deletesContactById() {
        service.deleteContact("1");
        assertNull(service.getContact("1"));
    }

    @Test
    void rejectsDeletionOfMissingContact() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("missing"));
    }

    @Test
    void rejectsNullContact() {
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
    }

    @Test
    void updatesFirstName() {
        service.updateFirstName("1", "Jamie");
        assertEquals("Jamie", service.getContact("1").getFirstName());
    }

    @Test
    void rejectsInvalidFirstNameUpdate() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("1", null));
    }

    @Test
    void rejectsFirstNameUpdateForMissingId() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("missing", "Jamie"));
    }

    @Test
    void updatesLastName() {
        service.updateLastName("1", "Jones");
        assertEquals("Jones", service.getContact("1").getLastName());
    }

    @Test
    void rejectsInvalidLastNameUpdate() {
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("1", "12345678901"));
    }

    @Test
    void rejectsLastNameUpdateForMissingId() {
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("missing", "Jones"));
    }

    @Test
    void updatesPhone() {
        service.updatePhone("1", "9375555678");
        assertEquals("9375555678", service.getContact("1").getPhone());
    }

    @Test
    void rejectsInvalidPhoneUpdate() {
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("1", "123"));
    }

    @Test
    void rejectsPhoneUpdateForMissingId() {
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("missing", "9375555678"));
    }

    @Test
    void updatesAddress() {
        service.updateAddress("1", "456 Oak St");
        assertEquals("456 Oak St", service.getContact("1").getAddress());
    }

    @Test
    void rejectsInvalidAddressUpdate() {
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("1", null));
    }

    @Test
    void rejectsAddressUpdateForMissingId() {
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("missing", "456 Oak St"));
    }
    @Test
    void deletingOneContactPreservesOtherContacts() {
        service.addContact(new Contact("2", "Jamie", "Jones", "9375555678", "Work"));
        service.deleteContact("1");
        assertNotNull(service.getContact("2"));
    }

    @Test
    void updatingContactPreservesId() {
        service.updateFirstName("1", "Jamie");
        assertEquals("1", service.getContact("1").getContactId());
    }
}
