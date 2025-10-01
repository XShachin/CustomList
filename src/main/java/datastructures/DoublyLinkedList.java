package datastructures;

import java.util.List;

/**
 *  DoublyLinkedList (Contact-Specific Implementation)
 * -----------------------------------------------------
 * This class provides a **true** doubly linked list implementation for `Contact` objects.
 *
 * Your Tasks:
 * TODO 1: Implement the `Node` class with `prev` and `next` pointers.
 * TODO 2: Implement `addContact()`:
 *         - Insert contacts in **sorted order** by last name.
 *         - Make sure **no duplicate contacts** are inserted (merge emails instead).
 * TODO 3: Implement `deleteContact()`:
 *         - Delete a contact based on first and last name.
 *         - Return `true` if deleted, `false` otherwise.
 * TODO 4: Implement `getEmailAddressesForContact()`:
 *         - Return the list of email addresses for a contact if found, `null` otherwise.
 * TODO 5: Implement `deleteEmailFromContact()`:
 *         - Delete a specific email from a contact.
 *         - Return `true` if the email was removed, `false` otherwise.
 * TODO 6: Implement `contains()`:
 *         - Check if the list contains a specific contact.
 *         - Return `true` if found, `false` otherwise.
 * TODO 7: Implement `mergeLists()`:
 *         - Merge another **sorted** `DoublyLinkedList` into this one while maintaining order.
 * TODO 8: Track the **number of nodes traversed** in relevant operations (e.g., `addContact()`, `deleteContact()`).
 *
 * Note: `mergeLists()` is **only implemented for `DoublyLinkedList`** for now.
 * The `SinglyLinkedList` and `ArrayBasedList` remain unsorted and insert-in-place.
 *
 * A Note: Design Decision (Contact-Specific Class):
 * - We are using `Contact` directly (instead of a generic type `T`)
 *   to support the `getAllContacts()` functionality efficiently.
 * - This makes it easier to manage contact-specific operations
 *   without additional type casting or complexity.
 * - While this design is specific to contacts, it could be
 *   generalized in the future if needed.
 *
 */
public class DoublyLinkedList extends AbstractContactList<Contact> {
    // TODO: Inner Node class for Doubly Linked List
    protected class Node {
        Contact data;
        Node prev;          // Automatically initialized to null
        Node next;          // Automatically initialized to null

        Node(Contact data) {
            this.data = data;
        }
    }

    private int     traversalCount; // Tracks the number of nodes traversed
    private Node    head;           // First node     // Automatically null
    private Node    tail;           // Last node      // Automatically null
    private int     size;           // Number of elements

    /** Constructor: Initializes an empty list */
    public DoublyLinkedList() {
        this.size = 0;
        this.traversalCount = 0;  // Initialize traversal counter
    }


    // TODO: Adds a contact to the list while maintaining sorted order (by last name).
    // TODO: Make sure no duplicate contacts are added. Merge emails instead.
    @Override
    public boolean addContact(Contact contact) {
        if (size == 0) {
            head = new Node(contact);
            size++;
            return true;
        } else {
            Node current = head;
            Node now = current;
            for (int i = 0; i < size; i++) {
                if (current.data.getLastName().equalsIgnoreCase(contact.getLastName()) &&
                        current.data.getFirstName().equalsIgnoreCase(contact.getFirstName())) {
                    List<String> emailAddresses = contact.getEmailAddresses();
                    for (int j = 0; j < emailAddresses.size(); j++) {
                        current.data.addEmail(emailAddresses.get(j));
                    }
                    return false;
                }
                if (current.data.getLastName().equalsIgnoreCase(contact.getLastName())) {
                    int comp = current.data.getFirstName().compareTo(contact.getFirstName());
                    if (comp > 0) {
                        if (i == 0) {
                            Node newNode = new Node(contact);
                            newNode.next = current;
                            traversalCount++;
                            current.prev = newNode;
                            traversalCount++;
                            head = newNode;
                            size++;
                            return true;
                        }
                        Node newNode = new Node(contact);
                        newNode.next = current;
                        traversalCount++;
                        newNode.prev = current.prev;
                        traversalCount++;
                        current.prev.next = newNode;
                        traversalCount++;
                        current.prev = newNode;
                        traversalCount++;
                        size++;
                        return true;
                    }
                }
                int comp = current.data.getLastName().compareTo(contact.getLastName());
                if (comp > 0) {
                    if (i == 0) {
                        Node newNode = new Node(contact);
                        newNode.next = current;
                        traversalCount++;

                        current.prev = newNode;
                        traversalCount++;
                        head = newNode;
                        size++;
                        return true;
                    }
                    Node newNode = new Node(contact);
                    newNode.next = current;
                    traversalCount++;
                    newNode.prev = current.prev;
                    traversalCount++;
                    current.prev.next = newNode;
                    traversalCount++;
                    current.prev = newNode;
                    traversalCount++;
                    size++;
                    return true;
                }
                now = current;
                current = current.next;
                traversalCount++;
            }
            Node newNode = new Node(contact);
            newNode.prev = now;
            traversalCount++;
            now.next = newNode;
            traversalCount++;
            tail = newNode;
            traversalCount++;
            size++;
            return true;

        }
    }



    // TODO: Deletes a contact based on last and first name.
    // TODO: Returns true if the contact was found and deleted, false otherwise.
    public boolean deleteContact(String lastName, String firstName) {
        lastName = lastName.trim();
        firstName = firstName.trim();
        Node current = head;
        for (int i = 0; i < size; i++) {
            if (current.data.getLastName().equalsIgnoreCase(lastName) &&
                    current.data.getFirstName().equalsIgnoreCase(firstName)) {
                if (i == 0) {
                    head = current.next;
                    traversalCount++;
                    current.prev = null;
                    traversalCount++;
                    size--;
                    return true;
                }
                if (i == size - 1) {
                    tail = current.prev;
                    traversalCount++;
                    current.prev.next = null;
                    traversalCount++;
                    size--;
                    return true;
                }
                current.next.prev = current.prev;
                traversalCount++;
                current.prev.next = current.next;
                traversalCount++;
                size--;
                return true;
            }
            current = current.next;
            traversalCount++;
        }

        return false;
    }

    // TODO: Returns the email addresses for a contact if found, otherwise returns null
    @Override
    public List<String> getEmailAddressesForContact(String lastName, String firstName) {
        lastName = lastName.trim();
        firstName = firstName.trim();
        Node current = head;
        for (int i = 0; i < size; i++) {
            if (current.data.getLastName().equalsIgnoreCase(lastName) &&
                    current.data.getFirstName().equalsIgnoreCase(firstName)) {
                return current.data.getEmailAddresses();
            }
            current = current.next;
            traversalCount++;
        }
        return null;
    }

    // TODO: Deletes an email from a contact if it exists.
    // TODO: Returns true if the email was removed, false otherwise.
    public boolean deleteEmailFromContact(String lastName, String firstName, String email) {
        lastName = lastName.trim();
        firstName = firstName.trim();
        Node current = head;
        for (int i = 0; i < size; i++) {
            if (current.data.getLastName().equalsIgnoreCase(lastName) &&
                    current.data.getFirstName().equalsIgnoreCase(firstName)) {
                if (current.data.deleteEmail(email)) {
                    return true;
                }
            }
            current = current.next;
            traversalCount++;
        }
        return false;
    }

    // TODO: Checks if Custom list contains a given contact.
    // TODO: Returns True if found false otherwise
    @Override
    public boolean contains( Contact data ) {
        Node current = head;
        for (int i = 0; i < size; i++) {
            if (current.data.getLastName().equalsIgnoreCase(data.getLastName()) &&
                    current.data.getFirstName().equalsIgnoreCase(data.getFirstName())) {
                return true;
            }
            current = current.next;
            traversalCount++;
        }
        return false;
    }

    // TODO: Merges another sorted DoublyLinkedList into this one while keeping order.
    public void mergeLists(DoublyLinkedList otherList) {
        if (otherList == null) {
            return;
        }

        java.util.Iterator<Contact> iterator = otherList.iterator();

        while(iterator.hasNext()) {
            Contact contact = iterator.next();
            this.addContact(contact);
        }
    }
    /**
     * TODO: Implement traversal counting in relevant methods (e.g., addContact, deleteContact)
     * This method returns the total number of nodes traversed.
     * Helpful when auto grading.
     */
    public int getTraversalCount() {
        return traversalCount;
    }


    // -------------------------------------------------------------------------------//
    // TODO Note: NO TODOs below this line. Focus on the tasks above.
    // -------------------------------------------------------------------------------//

    /**
     * Returns the number of contacts in the list.
     */
    public int getNumberOfContacts() {
        return size;
    }

    /** Iterator for AbstractContactList  (ArrayList) */
    @Override
    public java.util.Iterator<Contact> iterator() { // // AbstractContactList requirement
        return new java.util.Iterator<Contact>() {
            private Node current = head;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public Contact next() {
                Contact data = current.data;
                current = current.next;
                traversalCount++;
                return data;
            }
        };
    }

    @Override
    public void clear() {
        head = tail = null;
        size = 0;
        traversalCount = 0;
    }

    /**
     * Returns true if the list is empty.
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Returns the number of elements in the list.
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * DO NOT EDIT:
     *  Standardized output for autograder
     */
    @Override
    public void printList() {
        // DO NOT EDIT: Standardized output format for autograder
        if (head == null) {
            System.out.println("\tContact list is empty.");
            return;
        }
        System.out.print(toPrintableString());  // Use the new method here
    }

    /**
     * DO NOT EDIT:
     *  Standardized output format for autograder
     */
    public String toPrintableString() {
        StringBuilder sb = new StringBuilder();
        Node current = head;
        while (current != null) {
            if (current.data instanceof Contact) {
                sb.append("\t").append(((Contact) current.data).toPrintableString()).append("\n");
            } else {
                sb.append("\t").append(current.data.toString()).append("\n");
            }
            current = current.next;
            traversalCount++;
        }
        return sb.toString();
    }
}