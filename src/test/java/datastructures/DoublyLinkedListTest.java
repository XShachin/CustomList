package datastructures;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class DoublyLinkedListTest {

    private DoublyLinkedList list;

    @BeforeEach
    void setup() {
        list = new DoublyLinkedList();
    }

    @Test
    void testAddContact_sortedInsertion() {
        // Insert contacts out of order by last name
        list.addContact(new Contact("Smith", "Alice"));
        list.addContact(new Contact("Adams", "Charlie"));
        list.addContact(new Contact("Brown", "ZZTop"));

        // Check sorted order using toPrintableString() output.
        String printed = list.toPrintableString();

        // Expect Adams -> Brown -> Smith (alphabetically by last name)
        assertTrue(
                printed.indexOf("adams") < printed.indexOf("brown") &&
                        printed.indexOf("brown") < printed.indexOf("smith"),
                "Contacts should be in sorted order by last name"
        );
        assertEquals(3, list.size());
    }

    @Test
    void testAddContact_duplicateMergesEmails() {
        Contact c1 = new Contact("Doe", "John");
        c1.addEmail("john@example.com");
        list.addContact(c1);

        // Add a new contact with same name but different email
        Contact c2 = new Contact("Doe", "John");
        c2.addEmail("john2@example.com");
        list.addContact(c2);

        // Should still only have one contact (merged)
        assertEquals(1, list.size(), "Duplicate contact -> do not increment size");

        // Emails should be merged from both contacts
        List<String> mergedEmails = list.getEmailAddressesForContact("Doe", "John");
        assertNotNull(mergedEmails);
        assertEquals(2, mergedEmails.size(), "Should merge both email addresses");
        assertTrue(mergedEmails.contains("john@example.com"));
        assertTrue(mergedEmails.contains("john2@example.com"));
    }

    @Test
    void testAddContact_duplicateMergesEmailsRobust() {
        // Test with different casing and extra whitespace
        Contact c1 = new Contact("Doe", "Jane");
        c1.addEmail("jane@example.com");
        list.addContact(c1);

        Contact c2 = new Contact("Doe", "Jane");
        c2.addEmail("  JANE@example.com  "); // Should normalize and merge
        list.addContact(c2);

        // Size should remain 1, and email list should contain only one normalized email.
        assertEquals(1, list.size(), "Duplicate contact should merge without increasing size");
        List<String> emails = list.getEmailAddressesForContact("Doe", "Jane");
        assertNotNull(emails);
        assertEquals(1, emails.size(), "Email duplicates should merge to one entry");
        assertTrue(emails.contains("jane@example.com"));
    }

    @Test
    void testDeleteContact_exists() {
        Contact c1 = new Contact("Smith", "John");
        list.addContact(c1);

        // Delete the contact and verify removal
        boolean deleted = list.deleteContact("Smith", "John");
        assertTrue(deleted, "Expected to delete existing contact");
        assertEquals(0, list.size());
    }

    @Test
    void testDeleteContact_notFound() {
        Contact c1 = new Contact("Jones", "Tim");
        list.addContact(c1);

        boolean deleted = list.deleteContact("Non", "Existent");
        assertFalse(deleted, "Should return false if contact is not found");
        assertEquals(1, list.size());
    }

    @Test
    void testDeleteContact_withWhitespace() {
        // Add a contact and then delete using names with extra whitespace.
        Contact c = new Contact("White", "Sam");
        list.addContact(c);
        boolean deleted = list.deleteContact("  white ", "  sam ");
        assertTrue(deleted, "Deleting contact should trim input names for matching");
        assertEquals(0, list.size());
    }

    @Test
    void testGetEmailAddressesForContact_exists() {
        Contact c1 = new Contact("Alpha", "Beta");
        c1.addEmail("ab@example.com");
        list.addContact(c1);

        List<String> emails = list.getEmailAddressesForContact("Alpha", "Beta");
        assertNotNull(emails, "Should return a list of emails for an existing contact");
        assertEquals(1, emails.size());
        assertEquals("ab@example.com", emails.get(0));
    }

    @Test
    void testGetEmailAddressesForContact_notFound() {
        List<String> emails = list.getEmailAddressesForContact("X", "Y");
        assertNull(emails, "Should return null if contact not found");
    }

    @Test
    void testDeleteEmailFromContact_exists() {
        Contact c1 = new Contact("Murray", "Bill");
        c1.addEmail("bm@example.com");
        c1.addEmail("bm2@example.com");
        list.addContact(c1);

        boolean removed = list.deleteEmailFromContact("Murray", "Bill", "bm2@example.com");
        assertTrue(removed, "Should remove the specified email");
        List<String> emails = list.getEmailAddressesForContact("Murray", "Bill");
        assertEquals(1, emails.size());
        assertFalse(emails.contains("bm2@example.com"), "Email should be removed");
    }

    @Test
    void testDeleteEmailFromContact_notFound() {
        Contact c1 = new Contact("Murray", "Bill");
        c1.addEmail("bm@example.com");
        list.addContact(c1);

        boolean removed = list.deleteEmailFromContact("Murray", "Bill", "NoSuchEmail@example.com");
        assertFalse(removed, "Should return false if the email doesn't exist");
    }

    @Test
    void testContains() {
        Contact c1 = new Contact("Solo", "Han");
        list.addContact(c1);

        assertTrue(list.contains(new Contact("Solo", "Han")));
        assertFalse(list.contains(new Contact("Skywalker", "Luke")));
    }

    @Test
    void testMergeLists() {
        // Prepare a list with some data
        list.addContact(new Contact("Adams", "Sue"));
        list.addContact(new Contact("Baker", "Al"));

        // Create another sorted list
        DoublyLinkedList other = new DoublyLinkedList();
        other.addContact(new Contact("Adams", "Sue"));  // duplicate contact
        other.addContact(new Contact("Costa", "Bob"));

        // Merge the two lists
        list.mergeLists(other);

        // After merging, expect:
        // - "Adams, Sue" should appear only once (with merged emails if any)
        // - "Baker, Al"
        // - "Costa, Bob"
        String printed = list.toPrintableString();
        assertTrue(printed.contains("adams, sue"));
        assertTrue(printed.contains("baker, al"));
        assertTrue(printed.contains("costa, bob"));

        // Verify that the merged list has the expected size
        assertEquals(3, list.size(), "Merged list should have 3 unique contacts");
    }

    @Test
    void testMergeLists_Large() {
        // Create first list with 10 contacts
        DoublyLinkedList list1 = new DoublyLinkedList();
        list1.addContact(new Contact("Anderson", "Alice"));
        list1.addContact(new Contact("Brown", "Bob"));
        list1.addContact(new Contact("King", "Karen"));
        list1.addContact(new Contact("Clark", "Charlie"));
        list1.addContact(new Contact("Davis", "Diana"));
        list1.addContact(new Contact("Johnson", "Jack"));
        list1.addContact(new Contact("Evans", "Evan"));
        list1.addContact(new Contact("Garcia", "George"));
        list1.addContact(new Contact("Harris", "Helen"));
        list1.addContact(new Contact("Lewis", "Larry"));

        // Create second list with 10 contacts interleaved with list1's order
        DoublyLinkedList list2 = new DoublyLinkedList();
        list2.addContact(new Contact("Baker", "Alice"));
        list2.addContact(new Contact("Dixon", "Derek"));
        list2.addContact(new Contact("Perez", "Pat"));
        list2.addContact(new Contact("Foster", "Frank"));
        list2.addContact(new Contact("Gonzalez", "Gina"));
        list2.addContact(new Contact("Irwin", "Ian"));
        list2.addContact(new Contact("Miller", "Megan"));
        list2.addContact(new Contact("Johnson", "Jace"));
        list2.addContact(new Contact("Carter", "Cathy"));
        list2.addContact(new Contact("Olsen", "Olivia"));

        // Merge list2 into list1.
        // This operation will call addContact() for each element in list2,
        // increasing the traversal count.
        list1.mergeLists(list2);

        // Verify the merged list is sorted (by last name).
        List<Contact> mergedContacts = list1.getAllContacts();
        for (int i = 1; i < mergedContacts.size(); i++) {
            assertTrue(
                    mergedContacts.get(i - 1).compareTo(mergedContacts.get(i)) <= 0,
                    "Contacts should be in sorted order"
            );
        }

        // Since there are no duplicates, we expect a total of 20 contacts.
        assertEquals(20, list1.size(), "Merged list should have 20 contacts");

        // Verify that the merge operation traversed nodes (traversal count > 0).
        assertTrue(list1.getTraversalCount() > 0, "Traversal count should increase during merge operation");

        List<Contact> contacts = list1.getAllContacts(); // we should have had getters/setters - use Java's
        assertEquals("anderson", contacts.get(0).getLastName().toLowerCase());
        assertEquals("johnson", contacts.get(13).getLastName().toLowerCase());
        assertEquals("jace", contacts.get(13).getFirstName().toLowerCase());

        assertEquals("johnson", contacts.get(14).getLastName().toLowerCase());
        assertEquals("jack", contacts.get(14).getFirstName().toLowerCase());
        // list1.printList();
    }

    @Test
    void testMergeWithEmptyList() {
        // Merge an empty list into a non-empty list
        list.addContact(new Contact("Green", "Alice"));
        DoublyLinkedList emptyList = new DoublyLinkedList();
        list.mergeLists(emptyList);
        assertEquals(1, list.size(), "Merging an empty list should leave the original list unchanged");

        // Merge a non-empty list into an empty list
        DoublyLinkedList newList = new DoublyLinkedList();
        newList.mergeLists(list);
        assertEquals(1, newList.size(), "Merging into an empty list should result in the original list");
    }

    @Test
    void testTraversalCount() {
        // Initially, traversal count should be zero.
        list.clear();
        assertEquals(0, list.getTraversalCount());

        // Add a contact and check that traversal count increases.
        list.addContact(new Contact("Zeta", "Test"));

        // Add a second contact to a non-empty list.
        list.addContact(new Contact("Beta", "Two"));
        int countAfterSecond = list.getTraversalCount();
        assertTrue(countAfterSecond > 0, "Traversal count should increase when adding a contact to a non-empty list.");
    }

    @Test
    void testTraversalCountEmptyList() {
        // Initially, traversal count should be zero.
        list.clear();

        assertEquals(0, list.getTraversalCount());

        // Add a contact and check that traversal count increases.
        list.addContact(new Contact("Zeta", "Test"));
        int countAfterFirst = list.getTraversalCount();
        assertTrue(countAfterFirst ==0, "Traversal count should traverse an empty list.");
    }

    /**
     * testTraversalCount_DeleteContact**
     * Purpose:
     *  When deleting a contact (especially one that isn’t at the head), the
     *  method must traverse the list.
     * This test checks that the deletion operation increments the traversal count.
     */
    @Test
    void testTraversalCount_DeleteContact() {
        list.addContact(new Contact("Alpha", "One"));
        list.addContact(new Contact("Beta", "Two"));
        list.addContact(new Contact("Gamma", "Three"));

        // Delete a contact not at the head.
        list.deleteContact("Beta", "Two");
        int deletionCount = list.getTraversalCount();
        assertTrue(deletionCount > 0, "Traversal count should increase when deleting a contact from a non-head position.");
    }

    /**
     * testTraversalCount_MergeLists
     * Purpose: Merging two lists should involve multiple calls to addContact
     * (and hence node traversals).
     *
     * This test verifies that the merge operation results in a
     * non-zero traversal count.
     *
     */
    @Test
    void testTraversalCount_MergeLists() {
        DoublyLinkedList list1 = new DoublyLinkedList();
        list1.addContact(new Contact("Alpha", "One"));
        list1.addContact(new Contact("Gamma", "Three"));
        DoublyLinkedList list2 = new DoublyLinkedList();
        list2.addContact(new Contact("Beta", "Two"));
        list2.addContact(new Contact("Delta", "Four"));

        // Merge list2 into list1.
        list1.mergeLists(list2);
        int mergeCount = list1.getTraversalCount();
        assertTrue(mergeCount > 0, "Traversal count should increase during the merge operation.");
    }

    @Test
    void testClear() {
        // Add some contacts then clear the list.
        list.addContact(new Contact("Test", "User"));
        list.addContact(new Contact("Demo", "User"));
        list.clear();
        assertTrue(list.isEmpty(), "List should be empty after clear");
        assertEquals(0, list.size());
    }

    //TODO:  -- Additional Tests. === for ordering ...

    @Test
    void testOrder_LastNameThenFirstName() {
        // Add contacts in an unsorted order.
        list.addContact(new Contact("Doe", "Alice"));
        list.addContact(new Contact("Smith", "Bob"));
        list.addContact(new Contact("Doe", "Charlie"));
        list.addContact(new Contact("Adams", "Zoe"));
        list.addContact(new Contact("Zlovenski", "Arthur"));
        list.addContact(new Contact("Johnson", "Gustaf"));
        list.addContact(new Contact("Kibuto", "Alice"));


        // Retrieve the list and verify the order.
        // Expected order when sorted by last name then first name:
        // 0, Adams, Zoe
        // 1, Doe, Alice
        // 2, Doe, Charlie
        // 3, Johnson, Gustaf
        // 4, Kibuto, Alice
        // 5, Smith, Bob
        // 6, Zlovenski, Arthur

        List<Contact> contacts = list.getAllContacts();
        assertEquals("adams", contacts.get(0).getLastName().toLowerCase());
        assertEquals("zoe", contacts.get(0).getFirstName().toLowerCase());

        assertEquals("doe", contacts.get(1).getLastName().toLowerCase());
        assertEquals("alice", contacts.get(1).getFirstName().toLowerCase());

        assertEquals("doe", contacts.get(2).getLastName().toLowerCase());
        assertEquals("charlie", contacts.get(2).getFirstName().toLowerCase());

        assertEquals("kibuto", contacts.get(4).getLastName().toLowerCase());
        assertEquals("alice", contacts.get(4).getFirstName().toLowerCase());

        assertEquals("smith", contacts.get(5).getLastName().toLowerCase());
        assertEquals("bob", contacts.get(5).getFirstName().toLowerCase());

        assertEquals("zlovenski", contacts.get(6).getLastName().toLowerCase());
        assertEquals("arthur", contacts.get(6).getFirstName().toLowerCase());
        // list.printList();
    } // testOrder_LastNameThenFirstName

    @Test
    void testOrder_FirstNameThenLastName_Incorrect() {
        // THIS test fails if correct order is implemented: lastName, firstName.
        // Add contacts in an unsorted order.
        list.addContact(new Contact("Doe", "Alice"));
        list.addContact(new Contact("Doe", "Charlie"));
        list.addContact(new Contact("Adams", "Zoe"));
        list.addContact(new Contact("Zlovenski", "Arthur"));
        list.addContact(new Contact("Smith", "Bob"));
        list.addContact(new Contact("Johnson", "Gustaf"));
        list.addContact(new Contact("Kibuto", "Alice"));

        // Retrieve the list and verify the order.
        // Expected order when sorted by last name then first name:
        // 0, Doe, Alice
        // 1, Kibuto, Alice
        // 2, Zlovenski, Arthur
        // 3, Smith, Bob
        // 4, Doe, Charlie
        // 5, Johnson, Gustaf
        // 6, Adams, Zoe

        // Expected order when sorted by first name then last name:
        List<Contact> contacts = list.getAllContacts();
        assertEquals("alice", contacts.get(0).getFirstName().toLowerCase());
        assertEquals("doe", contacts.get(0).getLastName().toLowerCase());

        assertEquals("alice", contacts.get(1).getFirstName().toLowerCase());
        assertEquals("kibuto", contacts.get(1).getLastName().toLowerCase());

        assertEquals("arthur", contacts.get(2).getFirstName().toLowerCase());
        assertEquals("Zlovenski", contacts.get(2).getLastName().toLowerCase());

        assertEquals("zoe", contacts.get(3).getFirstName().toLowerCase());
        assertEquals("adams", contacts.get(3).getLastName().toLowerCase());
        // list.printList();
    } // testOrder_FirstNameThenLastName

    @Test
    void testOrder_GetEmailAddressesForContact_Correct() {
        // Create a contact with lastName "Raymond" and firstName "Eric"
        String firstName    = "Eric";
        String lastName     = "Raymond";

        Contact c1 = new Contact( lastName, firstName );
        String email1 = "eric@opensource.org";
        String email2 = "eric.raymond@linux.org";
        String expectedEmailString = "[" + email1 + "]";

        c1.addEmail(email1);
        list.addContact(c1);

        // Using the correct order (lastName, firstName) should return the email list.
        List<String> emails = list.getEmailAddressesForContact( lastName, firstName );
        assertNotNull(emails, "Correct order should find the contact and return emails");
        assertEquals(1, emails.size(), "Correct order should return exactly one email");

        // Compare the expected string with the actual email list string representation.
        assertEquals(expectedEmailString, emails.toString(), "The email list string should match the expected value");
        System.out.println(emails.toString());

        // Now, use reversed order (firstName, lastName) which should fail to find the contact.
        List<String> emailsReversed = list.getEmailAddressesForContact( firstName, lastName );
        assertNull(emailsReversed, "Reversed order (first name, last name) should not find the contact and return null");
    }

    @Test
    void testOrder_GetEmailAddressesForContact_ExactMatchCorrect() {
        // Multiple Emails
        // Create a contact with lastName "Raymond" and firstName "Eric"
        String firstName    = "Eric";
        String lastName     = "Raymond";
        Contact c1 = new Contact( lastName, firstName );
        String email1 = "eric@opensource.org";
        String email2 = "eric.raymond@linux.org";
        String expectedEmailString = "[" + email1 + ", " + email2 + "]";;

        // Add multiple emails.
        c1.addEmail( email1 );
        c1.addEmail( email2 );
        list.addContact(c1);

        // Retrieve the list of emails using the correct parameter order.
        List<String> emails = list.getEmailAddressesForContact( lastName, firstName );

        // Make sure that the email list is not null.
        assertNotNull( emails, "Should return a list of emails for an existing contact" );

        // Compare the expected string with the actual email list string representation.
        assertEquals(expectedEmailString, emails.toString(), "The email list string should match the expected value");
    }

    @Test
    void testOrder_DeleteEmailFromContact_Correct() {
        // Create a contact with lastName "Smith" and firstName "Alice"
        String lastName = "Torvalds";
        String firstName = "Linus";
        String email1 = "torvalds@linuxfoundation.org";

        Contact c1 = new Contact( lastName, firstName );
        c1.addEmail(email1);
        list.addContact(c1);

        // Using the correct order (lastName, firstName) to delete the email should succeed.
        boolean deleteCorrect = list.deleteEmailFromContact( lastName, firstName, email1 );
        assertTrue(deleteCorrect, "Correct order should delete the email successfully");

        // Re-add the contact with the email for testing the reversed order.
        list.clear();
        Contact c2 = new Contact( lastName, firstName  );
        c2.addEmail(email1);
        list.addContact(c2);

        // Using reversed order (firstName, lastName) to attempt deletion should fail.
        boolean deleteReversed = list.deleteEmailFromContact( firstName, lastName, email1 );
        assertFalse(deleteReversed, "Reversed order (first name, last name) should not delete the email and return false");

        // Verify that the email still exists using the correct order.
        List<String> emails = list.getEmailAddressesForContact( lastName, firstName );
        assertNotNull(emails, "The email list should still exist for the contact when using the correct order");
        assertTrue(emails.contains( email1 ), "The email should still be present after failed deletion with reversed parameters");
    }

    // --- INCORRECT Orders tested - these should fail if student implemented order 'correctly'
    @Test
    void testOrder_GetEmailAddressesForContact_Incorrect() {

        String firstName    = "Eric";
        String lastName     = "Raymond";
        Contact c1 = new Contact( lastName, firstName );
        String email1 = "eric@opensource.org";
        String email2 = "eric.raymond@linux.org";
        String expectedEmailString = "[" + email1 + "]";

        c1.addEmail(email1);
        list.addContact(c1);

        // Using the incorrect order (firstName, lastName) should return the email list - if incorrectly implemented
        List<String> emails = list.getEmailAddressesForContact( firstName, lastName );
        assertNotNull(emails, "[incorrect order test]: If correctly implemented this test *will* fail getting contact and return emails");
        assertEquals(1, emails.size(), "If correctly implemented this order should NOT return exactly one email");

        // Compare the expected string with the actual email list string representation.
        assertEquals(expectedEmailString, emails.toString(), "[incorrect order test]:The email list string should match the expected value");
        System.out.println(emails.toString());

        // Now, use reversed order should fail to find the contact.
        List<String> emailsReversed = list.getEmailAddressesForContact(lastName, firstName );
        assertNull(emailsReversed, "[incorrect order test]: Reversed order (first name, last name) should not find the contact and return null");
    }


    @Test
    void testOrder_DeleteEmailFromContact_Incorrect() {
        String lastName = "Torvalds";
        String firstName = "Linus";
        String email1 = "torvalds@linuxfoundation.org";

        Contact c1 = new Contact( lastName, firstName );
        c1.addEmail(email1);
        list.addContact(c1);

        // Using the incorrect order (firstName, lastName) to delete the email should succeed if incorretly implemented
        boolean deleteCorrect = list.deleteEmailFromContact( firstName, lastName, email1 );
        assertTrue(deleteCorrect, "IF using Incorrect order should delete the email successfully");

        // Re-add the contact with the email for testing the reversed order.
        list.clear();
        Contact c2 = new Contact( lastName, firstName  );
        c2.addEmail(email1);
        list.addContact(c2);

        // Using reversed order (lastName, firstName) to attempt deletion should fail. [assertFalse]
        boolean deleteReversed = list.deleteEmailFromContact( lastName, firstName, email1 );
        assertFalse(deleteReversed, "[Incorrect] Reversed order (last name, first name) should not delete the email and return false");

        // Verify that the email still exists using the in-correct order....
        List<String> emails = list.getEmailAddressesForContact( firstName, lastName );
        assertNotNull(emails, "The email list should still exist for the contact when using the correct order");
        assertTrue(emails.contains( email1 ), "The email should still be present after failed deletion with reversed parameters");
    }

}