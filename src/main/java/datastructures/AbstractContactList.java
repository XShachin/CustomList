package datastructures;

import java.util.ArrayList;
import java.util.List;


public abstract class AbstractContactList<T extends Comparable<T>> implements CustomList<T>, Iterable<T> {
    // Common method for all list types
    @Override
    public List<T> getAllContacts() {
        List<T> contacts = new ArrayList<>();
        for (T item : this) {  // Iterating over the current list
            contacts.add(item);
        }
        return contacts;
    }

    // Force subclasses to define how iteration works
    @Override
    public abstract java.util.Iterator<T> iterator();
}