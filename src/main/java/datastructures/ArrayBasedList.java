package datastructures;

import java.util.ArrayList;
import java.util.List;

/**
 * ArrayBasedList<T> (Using Java's Built-in ArrayList)
 * -----------------------------------------------------
 * This class provides an **unsorted** list using Java’s ArrayList<T>.
 *
 * It does NOT:
 *   - Maintain a sorted order.
 *   - Check for duplicate contacts.
 *   - Track the number of elements traversed.
 *
 * Your task in `DoublyLinkedList<T>`:
 *   - **Implement sorted insertion (by last name).**
 *   - **Ensure no duplicate contacts are inserted.**
 *   - **Track the number of nodes traversed in operations.**
 *
 * This class allows dynamic array resizing and provides basic list operations.
 */
public class ArrayBasedList<T> extends AbstractContactList<Contact> {
    private List<Contact> list;

    public ArrayBasedList() {
        this.list = new ArrayList<>();
    }


    @Override
    public void clear() {
        list.clear();  // Clears all contacts from the ArrayList
    }

    @Override
    public java.util.Iterator<Contact> iterator() { // AbstractContactList requirement
        return list.iterator();  // Since it's an ArrayList<T>
    }

    @Override
    public boolean addContact(Contact contact) {
        // Simply add to the end (NO sorting, NO duplicate checking)
        return list.add(contact);
    }

    @Override
    public boolean deleteContact(String lastName, String firstName) {
        return list.removeIf(contact ->
                contact instanceof Contact &&
                        ((Contact) contact).getLastName().equals(lastName) &&
                        ((Contact) contact).getFirstName().equals(firstName));
    }

    @Override
    public List<String> getEmailAddressesForContact(String lastName, String firstName) {
        throw new UnsupportedOperationException("This method is only implemented in DoublyLinkedList.");
        // return null; // returns either an email address or null if not in Email list.
    }
    @Override
    public boolean deleteEmailFromContact(String lastName, String firstName, String email) {
        throw new UnsupportedOperationException("This method is only implemented in DoublyLinkedList.");
        // return true;  // This would be the return value if deleting an existing email

    }

    @Override
    public int getNumberOfContacts() {
        return list.size();
    }

    @Override
    public boolean contains(Contact data) {
        return list.contains(data);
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
        for (Contact contact : list) {  // Using Java's ArrayList
            if (contact instanceof Contact) {
                sb.append("\t").append(((Contact) contact).toPrintableString()).append("\n");
            } else {
                sb.append("\t").append(contact.toString()).append("\n");
            }
        }
        return sb.toString();
    }
}