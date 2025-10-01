package datastructures;

import java.util.ArrayList;
import java.util.List;

/**
 * Contact (Contact-Specific Implementation)
 * -----------------------------------------------------
 * This class represents an individual contact with:
 * - A first name and last name
 * - A list of associated email addresses
 *
 * Your Tasks:
 * TODO 1: Implement `addEmail()`:
 *         - Ensure that duplicate emails are **not added**.
 *         - Note: `emailAddresses` is a standard Java `List`.
 *
 * TODO 2: Implement `deleteEmail()`:
 *         - Remove the specified email if it exists.
 *         - Return `true` if the email was deleted, `false` otherwise.
 *         - Note: `emailAddresses` is a standard Java `List`.
 *
 * Design Decision:
 * - We are using `Contact` directly to support functionality like `getAllContacts()`.
 * - This structure allows efficient handling of contact-specific operations
 *   without additional complexity or type casting.
 *
 * -------------------------------------------------------------------------------
 * TODO Note: NO TODOs below this line. Focus on the tasks above.
 * -------------------------------------------------------------------------------
 */
public class Contact implements Comparable<Contact> {
    private String lastName;
    private final String firstName;
    private final List<String> emailAddresses; // Note: Java List methods here

    // Constructor accepts CustomList implementation for emails
    public Contact(String lastName, String firstName ) {
        this.lastName = normalizeName(lastName);
        this.firstName = normalizeName(firstName);
        this.emailAddresses = new ArrayList<>(); // Note: ArrayList
    }

    private String normalizeName(String name) {
        return name == null ? "" : name.trim().toLowerCase();
    }

    // TODO: Implement, make sure there are no duplicate email, Note: emailAddresses are a java List
    public void addEmail(String email) {
        if (email != null && email != "") {
            email = email.trim();
        }
        int check = 0;
        int size = emailAddresses.size();
        for (int i = 0; i < size; i++) {
            if (email != null) {
                if(emailAddresses.get(i) == email || emailAddresses.get(i).equalsIgnoreCase(email)) {
                    check = 1;
                }
            }
        }

        if (check == 0 && email != null && email != "") {
            emailAddresses.add(email);
        } else {
            System.out.println("Email address already in Array");
        }
    }

    // TODO:  Implement, remove email if present, Note: emailAddresses are a java List
    public boolean deleteEmail(String email) {
        int size = emailAddresses.size();
        for (int i = 0; i < size; i++) {
            if(emailAddresses.get(i) == email) {
                emailAddresses.remove(i);
                return true;
            }
        }
        System.out.println("Email address not in Array");

        return false;
    }
    // TODO: Implement, make sure there are no duplicate email, Note: emailAddresses are a java List

    // -------------------------------------------------------------------------------//
    // TODO Note: NO TODOs below this line. Focus on the tasks above.
    // -------------------------------------------------------------------------------//


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Contact contact = (Contact) obj;

        // Case-insensitive comparison + null safety
        return (lastName != null && lastName.equalsIgnoreCase(contact.lastName)) &&
                (firstName != null && firstName.equalsIgnoreCase(contact.firstName));
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = normalizeName(lastName);
    }

    public String getFirstName() {
        return firstName;
    }

    public List<String> getEmailAddresses() {
        return emailAddresses;
    }

    public void setEmailAddresses(List<String> newEmails) {
        this.emailAddresses.clear();
        for (String email : newEmails) {
            addEmail(email);
        }
    }

    @Override
    public int compareTo(Contact other) {
        int lastNameComp = this.lastName.compareTo(other.lastName);
        return (lastNameComp != 0) ? lastNameComp : this.firstName.compareTo(other.firstName);
    }

    @Override
    public String toString() {
        return "Contact{" +
                "lastName='" + lastName + '\'' +
                ", firstName='" + firstName + '\'' +
                ", emailAddresses=" + emailAddresses +
                '}';
    }
    public String toPrintableString() {
        return String.format("%s, %s: %s", lastName, firstName, emailAddresses);
    }
}