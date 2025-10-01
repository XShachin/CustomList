package datastructures;

import java.util.List;

/**
 * CustomList<T> (Interface for List Implementations)
 * -----------------------------------------------------
 * This interface defines the common methods that must be implemented
 * by all list types: SinglyLinkedList, DoublyLinkedList, and ArrayBasedList.
 */
public interface CustomList<T> extends Iterable<T> {  // Added Iterable<T>
    boolean             addContact(T contact);
    boolean             deleteContact(String lastName, String firstName);
    boolean             deleteEmailFromContact(String lastName, String firstName, String email);

    int                 getNumberOfContacts();
    boolean             contains(T data);
    int                 size();
    boolean             isEmpty();
    void                printList();
    List<String>        getEmailAddressesForContact(String lastName, String firstName);
    List<T>             getAllContacts();

    void                clear();

    @Override
    java.util.Iterator<T> iterator();  // Ensure iterator() is implemented
}