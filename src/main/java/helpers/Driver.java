package helpers;

import datastructures.*;

import java.io.*;

import java.util.List;

import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Driver {
    private static final Logger logger = Logger.getLogger(Driver.class.getName());

    static boolean debugMode    = false;
    static String filename      = "contacts.csv";
    static String commandFile   = null;
    static String listType      = "doubly";  // doubly, singly, or array
    static String mergeFile     = null;

    // Process each command
    private static boolean processCommand(String line, CustomList<Contact> contactList) {
        String[] parts = line.split("\\s+", 2);
        String command = parts[0].toLowerCase();
        String[] args = parts.length > 1 ? parts[1].split(",\\s*") : new String[0];

        switch (command) {
            case "addcontact":
                handleAddContact(args, contactList);
                break;
            case "deletecontact":
                handleDeleteContact(args, contactList);
                break;
            case "lengthcontacts":
                System.out.println("\tNumber of contacts: " + contactList.getNumberOfContacts());
                break;
            case "getemailaddress":
                if (args.length == 2) {
                    handleGetEmailAddress(args[0], args[1], contactList);
                } else {
                    System.out.println("Error: getemailaddress requires first and last name.");
                }
                break;
            case "isemptycontactlist":
                System.out.println("\tList is empty: " + contactList.isEmpty());
                break;
            case "deleteemail":
                if (args.length == 3) {
                    handleDeleteEmail(args[0], args[1], args[2], contactList);
                } else {
                    System.out.println("Error: deleteemail requires first name, last name, and email.");
                }
                break;
            case "p":
            case "printcontacts":
                System.out.println("\nCurrent Contact List:");
                contactList.printList();
                break;
            case "m":
            case "menu":
                displayMenu();
                break;
            case "merge":
                if (args.length == 1) {
                    handleMergeList(args[0], contactList);
                } else {
                    System.out.println("Error: merge requires a filename.");
                }
                break;
            case "s":
            case "summary":
                handleSummary(contactList);
                break;
            case "export":
                if (args.length == 1) {
                    handleExport(args[0], contactList);
                } else {
                    System.out.println("Error: export requires a filename.");
                }
                break;
            case "q":
            case "exit":
                System.out.println("Exiting interactive mode.");
                System.exit(0);
                return false;  // Signal to exit loop
            default:
                System.out.println("Unknown command: >" + command + "<");
        }
        return true;
    }

    private static void displayMenu() {
        System.out.println("\nAvailable Commands:");
        System.out.println("\taddcontact <lastName>, <firstName>, <email1>, <email2>, ...");
        System.out.println("\tdeletecontact <lastName>, <firstName>");
        System.out.println("\tlengthcontacts - Show the number of contacts");
        System.out.println("\tgetemailaddress <firstName>, <lastName>");
        System.out.println("\tisemptycontactlist - Check if the contact list is empty");
        System.out.println("\tdeleteemail <firstName>, <lastName>, <email>");
        System.out.println("\tprintcontacts - Display the contact list");
        System.out.println("\texport <filename> - Export contacts to CSV");
        System.out.println("\tmerge <filename> - Merge contacts from another CSV file");
        System.out.println("\ts or summary - Display total contacts and emails");
        System.out.println("\tm or menu - Display this menu");
        System.out.println("\te or exit - Exit the program\n");

        System.out.println("Note:");
        System.out.println("\t- Default list type: **Doubly Linked List** (sorted, merge supported)");
        System.out.println("\t- Singly Linked List is **NOT sorted** and does NOT support merge operations.");
        System.out.println("\t- Array Basad List is **NOT sorted** and does NOT support merge operations.");

    }

    private static void handleSummary(CustomList<Contact> contactList) {
        int totalEmails = 0;
        for (Contact contact : contactList.getAllContacts()) {
            totalEmails += contact.getEmailAddresses().size();
        }
        System.out.println("Total Contacts: " + contactList.getNumberOfContacts());
        System.out.println("Total Emails: " + totalEmails);
    }

    private static void handleExport(String filename, CustomList<Contact> contactList) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (Contact contact : contactList.getAllContacts()) {
                writer.write(contact.toPrintableString());
                writer.newLine();
            }
            System.out.println("\tExported contact list to: " + filename);
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Error while exporting contacts", e);
        }
    }

    private static void handleAddContact(String[] args, CustomList<Contact> contactList) {
        if (args.length >= 2) {
            Contact contact = new Contact(args[0], args[1]);

            boolean emailAdded = false;  // Track if any new email was added

            for (int i = 2; i < args.length; i++) {
                if (!args[i].isEmpty()) {
                    if (!contact.getEmailAddresses().contains(args[i])) {
                        contact.addEmail(args[i]);
                        emailAdded = true;
                    }
                }
            }
            if (contactList.addContact(contact)) {
                System.out.println("\tAdded Contact: " + args[0] + ", " + args[1]);
            } else {
                if (emailAdded) {
                    System.out.println("\tContact already exists: " + args[0] + ", " + args[1] +
                            ". Added new email(s).");
                } else {
                    System.out.println("\tContact already exists: " + args[0] + ", " + args[1] +
                            ". No new emails added.");
                }
            }
        } else {
            System.out.println("Error: addcontact requires at least first and last name.");
        }
    }

    private static void handleDeleteContact(String[] args, CustomList<Contact> contactList) {
        if (args.length == 2) {
            contactList.deleteContact(args[0], args[1]);
            System.out.println("\tDeleted Contact: " + args[0] + ", " + args[1]);
        } else {
            System.out.println("Error: deletecontact requires first and last name.");
        }
    }

    private static void handleGetEmailAddress(String firstName, String lastName, CustomList<Contact> contactList) {
        List<String> emails = contactList.getEmailAddressesForContact(firstName, lastName);
        if (emails != null && !emails.isEmpty()) {
            System.out.println("\tEmails for " + firstName + " " + lastName + ": " + emails);
        } else {
            System.out.println("\tNo emails found for " + firstName + " " + lastName + ".");
        }
    }

    private static void handleDeleteEmail(String firstName, String lastName, String email, CustomList<Contact> contactList) {
        boolean result = contactList.deleteEmailFromContact(firstName, lastName, email);
        System.out.println("\tEmail deleted: " + result);
    }


    private static void handleMergeList(String filename, CustomList<Contact> contactList) {
        if (contactList instanceof DoublyLinkedList) {
            DoublyLinkedList otherList = new DoublyLinkedList();
            try {
                populateListFromFile(otherList, filename);
                ((DoublyLinkedList) contactList).mergeLists(otherList);
                System.out.println("\tMerged contacts from: " + filename);
            } catch (Exception e) {
                System.out.println("Error: Failed to merge contacts from '" + filename + "'.");
                logger.log(Level.SEVERE, "Error during merging process", e);
            }
        } else {
            System.out.println("\tError: mergelist is only supported for DoublyLinkedList.");
            System.out.println("\tTip: Use '--datastruct doubly' when starting the program.");
        }
    }

    private static void populateListFromFile(CustomList<Contact> list, String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Remove BOM if present
                if (line.startsWith("\uFEFF")) {
                    line = line.substring(1);
                }
                String[] parts = line.split(",\\s*");
                if (parts.length >= 2) {
                    Contact contact = new Contact(parts[0].trim(), parts[1].trim() );
                    for (int i = 2; i < parts.length; i++) {
                        if (!parts[i].isEmpty()) {
                            contact.addEmail(parts[i]);
                        }
                    }
                    list.addContact(contact);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: File '" + filename + "' not found. Please check the path.");
        } catch (IOException e) {
            System.out.println("Error: An I/O error occurred while reading the file '" + filename + "'.");
            logger.log(Level.SEVERE, "I/O error while reading file", e);
        }
    }

    /**
     * Creates the desired contact list based on the specified data structure type.
     *
     * Default: "doubly" (sorted with merge support)
     *
     * Notes:
     * - "doubly" → Maintains **sorted order** and supports merge operations.
     * - "singly" → **NOT sorted**. Simpler structure with limited features (no merge support).
     * - "array"  → Basic array-based list (no sorting guarantees).
     */
    private static CustomList<Contact> createCustomList() {
        switch (listType) {
            case "doubly":
                return new DoublyLinkedList();
            case "array":
                return new ArrayBasedList<>();
            case "singly":
            default:
                return new SinglyLinkedList<>();
        }
    }

    public static void main(String[] args) {
        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "--datastruct":
                    listType = args[++i].toLowerCase();
                    break;
                case "--contacts":
                    filename = args[++i];
                    break;
                case "--commands":
                    commandFile = args[++i];
                    break;
                case "--merge":
                    if (i + 1 < args.length) {
                        mergeFile = args[i + 1];
                        i++;
                    }
                    break;
                case "--debug":
                    debugMode = true;
                    break;
                default:
                    System.out.println("Unknown argument: " + args[i]);
            }
        }

        if (debugMode) {
            System.out.println("*** Debug mode is enabled.");
            System.out.println("*** Using list type: " + listType);
            System.out.println("*** Contacts file: " + filename);
            if (commandFile != null) {
                System.out.println("*** Commands file: " + commandFile);
            } else {
                System.out.println("*** Interactive mode enabled.");
            }
            if (mergeFile != null) {
                System.out.println("*** Merge file: " + mergeFile);
            }
        }

        CustomList<Contact> contactList = createCustomList();
        populateListFromFile(contactList, filename);

        if (mergeFile != null) {
            handleMergeList(mergeFile, contactList);
        }
        System.out.println("\nInitial Contact List:");
        contactList.printList();

        if (commandFile != null) {
            System.out.println("\nProcessing Commands from File:");
            try (BufferedReader commandReader = new BufferedReader(new FileReader(commandFile))) {
                String line;
                boolean isFirstLine = true;
                while ((line = commandReader.readLine()) != null) {
                    // Remove BOM if present in the first line
                    if (isFirstLine && line.startsWith("\uFEFF")) {
                        line = line.substring(1);
                        isFirstLine = false;
                    }
                    processCommand(line, contactList);
                }
            } catch (IOException e) {
                logger.log(Level.SEVERE, "Error while processing commands", e);
            }
        } else {
            Scanner scanner = new Scanner(System.in);
            System.out.println("\nInteractive Mode: Type 'menu' for options, 'exit' to quit.");
            while (true) {
                System.out.print("> ");
                String input = scanner.nextLine();
                if (!processCommand(input, contactList)) {  // Break when 'exit' is processed
                    break;
                }
            }
        }
        System.out.println("\nFinal Contact List:");
        contactList.printList();
    }
}