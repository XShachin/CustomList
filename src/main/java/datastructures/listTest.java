package datastructures;


import javax.xml.crypto.Data;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class listTest {
    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();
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
        list.printList();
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
     // testOrder_FirstNameThenLastName
    }

}
