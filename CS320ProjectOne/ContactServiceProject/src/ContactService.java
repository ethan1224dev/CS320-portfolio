// ContactService.java
import java.util.HashMap;
import java.util.Map;

public class ContactService {
    // fast lookup by contactId
    private final Map<String, Contact> contacts = new HashMap<>();

    // if contact is null or ID already exists, throw an error.
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }
        String id = contact.getContactId();
        if (id == null) {
            throw new IllegalArgumentException("Contact ID cannot be null");
        }
        if (contacts.containsKey(id)) {
            throw new IllegalArgumentException("Duplicate ID");
        }
        contacts.put(id, contact);
    }

    // delete a contact. returns true if deleted, false if not found.
    public boolean deleteContact(String contactId) {
        if (contactId == null) {
            throw new IllegalArgumentException("Contact ID cannot be null");
        }
        return contacts.remove(contactId) != null;
    }

    // update first name by contactId
    public void updateFirstName(String contactId, String newFirstName) {
        Contact c = findExisting(contactId);
        c.setFirstName(newFirstName);
    }

    // last name
    public void updateLastName(String contactId, String newLastName) {
        Contact c = findExisting(contactId);
        c.setLastName(newLastName);
    }

    // phone number
    public void updatePhone(String contactId, String newPhone) {
        Contact c = findExisting(contactId);
        c.setPhone(newPhone);
    }

    // address
    public void updateAddress(String contactId, String newAddress) {
        Contact c = findExisting(contactId);
        c.setAddress(newAddress);
    }

    // return a copy or the actual object
    public Contact getContact(String contactId) {
        if (contactId == null) {
            throw new IllegalArgumentException("Contact ID cannot be null");
        }
        return contacts.get(contactId);
    }

    // check if contact exists and return it, otherwise throw an error
    private Contact findExisting(String contactId) {
        if (contactId == null) {
            throw new IllegalArgumentException("Contact ID cannot be null");
        }
        Contact c = contacts.get(contactId);
        if (c == null) {
            throw new IllegalArgumentException("Contact with ID not found: " + contactId);
        }
        return c;
    }
}