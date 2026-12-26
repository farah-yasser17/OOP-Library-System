
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Library library = new Library();

        int choice;

        do {

            System.out.println("\n===== Library Lending System =====");
            System.out.println("1. Add Item");
            System.out.println("2. Add Member");
            System.out.println("3. Borrow Item");
            System.out.println("4. Return Item");
            System.out.println("5. List Catalog");
            System.out.println("6. Print Report");
            System.out.println("7. Exit");

            choice = readInt(input, "Enter your choice: ");

            switch (choice) {

                case 1: {
                    System.out.println("Choose Item Type:");
                    System.out.println("1. Book");
                    System.out.println("2. Magazine");
                    System.out.println("3. DVD");

                    int type = readInt(input, "Enter type: ");

                    try {

                        if (type == 1) {

                            System.out.print("Enter Book Title: ");
                            String title = input.nextLine();

                            System.out.print("Enter Author: ");
                            String author = input.nextLine();

                            int pages = readInt(input, "Enter Number of Pages: ");

                            Book book = new Book(title, author, pages);
                            library.addItem(book);

                            System.out.println("Book added successfully!");
                            System.out.println("Item ID: " + book.getId());

                        } else if (type == 2) {

                            System.out.print("Enter Magazine Title: ");
                            String title = input.nextLine();

                            int issueNumber = readInt(input, "Enter Issue Number: ");

                            Magazine magazine = new Magazine(title, issueNumber);
                            library.addItem(magazine);

                            System.out.println("Magazine added successfully!");
                            System.out.println("Item ID: " + magazine.getId());

                        } else if (type == 3) {

                            System.out.print("Enter DVD Title: ");
                            String title = input.nextLine();

                            int runtimeMinutes = readInt(input, "Enter Runtime in Minutes: ");

                            DVD dvd = new DVD(title, runtimeMinutes);
                            library.addItem(dvd);

                            System.out.println("DVD added successfully!");
                            System.out.println("Item ID: " + dvd.getId());

                        } else {
                            System.out.println("Invalid item type!");
                        }

                    } catch (IllegalArgumentException e) {
                        System.out.println("Could not add item: " + e.getMessage());
                    }

                    break;
                }

                case 2: {

                    System.out.print("Enter Member ID: ");
                    String memberId = input.nextLine();

                    System.out.print("Enter Member Name: ");
                    String name = input.nextLine();

                    int maxAllowed = readInt(input, "Enter Maximum Allowed Items: ");

                    try {

                        Member member = new Member(memberId, name, maxAllowed);
                        library.addMember(member);

                        System.out.println("Member added successfully!");

                    } catch (IllegalArgumentException e) {
                        System.out.println("Could not add member: " + e.getMessage());
                    }

                    break;
                }

                case 3: {

                    System.out.print("Enter Member ID: ");
                    String memberId = input.nextLine();

                    System.out.print("Enter Item ID: ");
                    String itemId = input.nextLine();

                    try {

                        library.borrowItem(memberId, itemId);
                        System.out.println("Item borrowed successfully!");

                    } catch (LibraryException e) {
                        System.out.println("Borrowing failed: " + e.getMessage());
                    }

                    break;
                }

                case 4: {

                    System.out.print("Enter Member ID: ");
                    String memberId = input.nextLine();

                    System.out.print("Enter Item ID: ");
                    String itemId = input.nextLine();

                    try {

                        library.returnItem(memberId, itemId);
                        System.out.println("Item returned successfully!");

                    } catch (LibraryException e) {
                        System.out.println("Returning failed: " + e.getMessage());
                    }

                    break;
                }

                case 5:
                    library.listCatalog();
                    break;

                case 6:
                    library.printReport();
                    break;

                case 7:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        input.close();
    }

    public static int readInt(Scanner input, String message) {

        while (true) {

            System.out.print(message);
            String value = input.nextLine();

            try {
                return Integer.parseInt(value);

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }
}
