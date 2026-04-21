// ContactTest.java
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContactTest {

    @Test
    void validContactCreation() {
        Contact c = new Contact("id123", "John", "Doe", "1234567890", "100 Main St");
        assertEquals("id123", c.getContactId());
        assertEquals("John", c.getFirstName());
        assertEquals("Doe", c.getLastName());
        assertEquals("1234567890", c.getPhone());
        assertEquals("100 Main St", c.getAddress());
    }

    @Test
    void contactIdCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(null, "John", "Doe", "1234567890", "100 Main St");
        });
    }

    @Test
    void contactIdTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345678901", "John", "Doe", "1234567890", "100 Main St"); // 11 chars
        });
    }

    @Test
    void firstNameNullOrTooLong() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("id1", null, "Doe", "1234567890", "Addr"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("id2", "abcdefghijkl", "Doe", "1234567890", "Addr")); // 12 chars
    }

    @Test
    void lastNameNullOrTooLong() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("id3", "John", null, "1234567890", "Addr"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("id4", "John", "abcdefghijkl", "1234567890", "Addr"));
    }

    @Test
    void phoneValidation() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("id5", "John", "Doe", "12345", "Addr"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("id6", "John", "Doe", "abcdefghij", "Addr"));
        // phone info stuff
        Contact c = new Contact("id7", "John", "Doe", "0123456789", "Addr");
        assertEquals("0123456789", c.getPhone());
    }

    @Test
    void addressValidation() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("id8", "John", "Doe", "1234567890", null));
        String longAddr = "This address string has way more than thirty characters";
        assertTrue(longAddr.length() > 30);
        assertThrows(IllegalArgumentException.class, () -> new Contact("id9", "John", "Doe", "1234567890", longAddr));
    }

    @Test
    void settersValidate() {
        Contact c = new Contact("id10", "J", "D", "1234567890", "A");
        // first name invalid testing
        assertThrows(IllegalArgumentException.class, () -> c.setFirstName(null));
        assertThrows(IllegalArgumentException.class, () -> c.setLastName(null));
        assertThrows(IllegalArgumentException.class, () -> c.setPhone("123")); // invalid
        assertThrows(IllegalArgumentException.class, () -> c.setAddress(null));
        // valid updates testing
        c.setFirstName("Jane");
        c.setLastName("Smith");
        c.setPhone("0987654321");
        c.setAddress("New Address");
        assertEquals("Jane", c.getFirstName());
        assertEquals("Smith", c.getLastName());
        assertEquals("0987654321", c.getPhone());
        assertEquals("New Address", c.getAddress());
    }
}
