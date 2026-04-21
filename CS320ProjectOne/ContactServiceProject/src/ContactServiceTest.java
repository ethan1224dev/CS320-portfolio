// ContactServiceTest.java
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContactServiceTest {
    private ContactService service;

    @BeforeEach
    void setup() {
        service = new ContactService();
    }

    @Test
    void addAndGetContact() {
        Contact c = new Contact("A1", "John", "Doe", "1234567890", "100 Main St");
        service.addContact(c);
        Contact fetched = service.getContact("A1");
        assertNotNull(fetched);
        assertEquals("John", fetched.getFirstName());
    }

    @Test
    void addDuplicateThrows() {
        Contact c1 = new Contact("dup", "A", "B", "1234567890", "Addr");
        Contact c2 = new Contact("dup", "X", "Y", "0987654321", "Addr2");
        service.addContact(c1);
        assertThrows(IllegalArgumentException.class, () -> service.addContact(c2));
    }

    @Test
    void deleteContact() {
        Contact c = new Contact("del", "John", "Doe", "1234567890", "100 Main St");
        service.addContact(c);
        assertTrue(service.deleteContact("del"));
        assertFalse(service.deleteContact("del")); // deleted stuff
        assertNull(service.getContact("del"));
    }

    @Test
    void updateFields() {
        Contact c = new Contact("up", "John", "Doe", "1234567890", "Addr");
        service.addContact(c);

        service.updateFirstName("up", "NewFirst");
        service.updateLastName("up", "NewLast");
        service.updatePhone("up", "0987654321");
        service.updateAddress("up", "New Address");

        Contact updated = service.getContact("up");
        assertEquals("NewFirst", updated.getFirstName());
        assertEquals("NewLast", updated.getLastName());
        assertEquals("0987654321", updated.getPhone());
        assertEquals("New Address", updated.getAddress());
    }

    @Test
    void updateNonexistentThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("nope", "X"));
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("nope", "X"));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("nope", "1234567890"));
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("nope", "Addr"));
    }

    @Test
    void updateWithInvalidValuesThrows() {
        Contact c = new Contact("bad", "J", "D", "1234567890", "Addr");
        service.addContact(c);
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("bad", null));
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("bad", null));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("bad", "short"));
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("bad", null));
    }
}

