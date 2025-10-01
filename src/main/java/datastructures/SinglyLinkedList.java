package datastructures;

import java.util.LinkedList;
import java.util.List;

/**
 * SinglyLinkedList<T> (Using Java's Built-in LinkedList)
 * -----------------------------------------------------
 * This class provides an **unsorted** singly linked list using Java’s LinkedList<T>.
 *
 * It does NOT:
 *   - Maintain a sorted order.
 *   - Check for duplicate contacts.
 *   - Track the number of nodes traversed.
 *
 * Your task in `DoublyLinkedList<T>`:
 *   - **Implement sorted insertion (by last name).**
 *   - **Ensure no duplicate contacts are inserted.**
 *   - **Track the number of nodes traversed in operations.**
 *
 * You will also implement `ArrayBasedList<T>` using Java’s `ArrayList<T>`.
 */
public class SinglyLinkedList<T> extends AbstractContactList<Contact> {

    private List<Contact> list;

    public SinglyLinkedList() {
        this.list = new LinkedList<>(); // Uses Java's built-in LinkedList<T>
    }

    @Override
    public void clear() {
        list.clear();  // Clears all elements from the linked list
    }

    @Override
    public java.util.Iterator<Contact> iterator() {
        return list.iterator();
    }
    @Override
    public boolean addContact(Contact contact) {
        // Simply add to the end (NO sorting, NO duplicate checking)
        return list.add(contact);
    }

    @Override
    public boolean deleteContact(String lastName, String firstName) {
        return list.removeIf(contact ->
                contact.getLastName().equalsIgnoreCase(lastName) &&
                        contact.getFirstName().equalsIgnoreCase(firstName));
    }

    @Override
    public int getNumberOfContacts() {
        return list.size();
    }

    @Override
    public boolean deleteEmailFromContact(String lastName, String firstName, String email) {
        throw new UnsupportedOperationException("This method is only implemented in DoublyLinkedList.");
        // return true;  // This would be the return value if deleting an existing email
    }

    @Override
    public List<String> getEmailAddressesForContact(String lastName, String firstName) {
        throw new UnsupportedOperationException("This method is only implemented in DoublyLinkedList.");
        // return null; // returns either an email address or null if not in Email list.
    }

    @Override
    public boolean contains(Contact contact) {
        for (Contact c : list) {
            if (c.getFirstName().equalsIgnoreCase(contact.getFirstName()) &&
                    c.getLastName().equalsIgnoreCase(contact.getLastName())) {
                return true;
            }
        }
        return false;
    }
    @Override
    public int size() {
        return list.size();
    }

    @Override
    public boolean isEmpty() {
        return list.isEmpty();
    }

    @Override
    public void printList() {
        // DO NOT EDIT: Standardized output format for autograder
        if (list.isEmpty()) {
            System.out.println("\tContact list is empty.");
        } else {
            System.out.print(toPrintableString());  // Use the new method here
        }
    }

    public String toPrintableString() {
        StringBuilder sb = new StringBuilder();
        for (Contact contact : list) {  // Using Java's LinkedList
            if (contact instanceof Contact) {
                sb.append("\t").append(((Contact) contact).toPrintableString()).append("\n");
            } else {
                sb.append("\t").append(contact.toString()).append("\n");
            }
        }
        return sb.toString();
    }
}