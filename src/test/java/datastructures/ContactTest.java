package datastructures;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContactTest {

    @Test
    public void testAddEmail_noDuplicates() {
        Contact c = new Contact("Smith", "John");
        c.addEmail("jsmith@example.com");
        c.addEmail("jsmith@example.com");  // duplicate

        // We expect only one email in the list
        assertEquals(1, c.getEmailAddresses().size(),
                "Should not add a duplicate email address");
    }

    @Test
    public void testAddEmail_noDuplicates_Case() {
        Contact c = new Contact("Hybinette", "MijaMoja");
        c.addEmail("MijaMoja@mac.com");
        c.addEmail("mijamoja@mac.com");  // duplicate

        // We expect only one email in the list
        assertEquals(1, c.getEmailAddresses().size(),
                "Should not add a duplicate email address");
    }

    @Test
    public void testAddEmail_newEmail() {
        Contact c = new Contact("Smith", "John");
        c.addEmail("jsmith@example.com");
        assertEquals(1, c.getEmailAddresses().size());
        assertTrue(c.getEmailAddresses().contains("jsmith@example.com"));
    }

    @Test
    public void testDeleteEmail_exists() {
        Contact c = new Contact("Smith", "John");
        c.addEmail("john@example.com");
        boolean removed = c.deleteEmail("john@example.com");
        assertTrue(removed, "Should return true when existing email is removed");
        assertEquals(0, c.getEmailAddresses().size());
    }

    @Test
    public void testDeleteEmail_notExists() {
        Contact c = new Contact("Smith", "John");
        c.addEmail("john@example.com");
        boolean removed = c.deleteEmail("nope@example.com");
        assertFalse(removed, "Should return false if email did not exist");
        assertEquals(1, c.getEmailAddresses().size());
    }

    @Test
    public void testAddEmail_nullOrEmpty() {
        Contact c = new Contact("Smith", "John");
        c.addEmail(null);
        c.addEmail("");
        // Depending on your design, you might expect that neither null nor empty emails are added.
        assertEquals(0, c.getEmailAddresses().size(),
                "Should not add null or empty email addresses");
    }

    @Test
    public void testAddEmail_trimsWhitespace() {
        Contact c = new Contact("Smith", "John");
        c.addEmail("  jsmith@example.com  ");
        // If you trim the email inside addEmail, then only the trimmed email is stored.
        assertTrue(c.getEmailAddresses().contains("jsmith@example.com"),
                "Email should be trimmed before storage");
        assertEquals(1, c.getEmailAddresses().size(),
                "Should only store the trimmed email once");
    }

    @Test
    public void testDeleteEmail_emptyList() {
        Contact c = new Contact("Smith", "John");
        boolean removed = c.deleteEmail("noemail@example.com");
        assertFalse(removed, "Deleting from an empty list should return false");
    }

}