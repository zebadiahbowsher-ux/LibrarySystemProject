import java.util.Scanner;

public class LibraryApp {
    public static void main(String[] args) {
        Inventory library = new Inventory();
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        while (choice != 6) {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Add Book      2. Borrow Book");
            System.out.println("3. Return Book   4. Search by Title");
            System.out.println("5. Print All     6. Exit");
            System.out.print("Select an option: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("Enter ID: ");
                        int id = Integer.parseInt(scanner.nextLine());
                        System.out.print("Enter Title: ");
                        String title = scanner.nextLine();
                        System.out.print("Enter Author: ");
                        String author = scanner.nextLine();
                        System.out.print("Enter ISBN: ");
                        String isbn = scanner.nextLine();
                        System.out.print("Enter Pages: ");
                        int pages = Integer.parseInt(scanner.nextLine());
                        library.addBook(new Book(id, title, author, isbn, pages));
                        break;
                    case 2:
                        System.out.print("Enter ID to borrow: ");
                        library.borrowBook(Integer.parseInt(scanner.nextLine()));
                        break;
                    case 3:
                        System.out.print("Enter ID to return: ");
                        library.returnBook(Integer.parseInt(scanner.nextLine()));
                        break;
                    case 4:
                        System.out.print("Enter title (full or partial): ");
                        library.searchByTitle(scanner.nextLine());
                        break;
                    case 5:
                        library.printAll();
                        break;
                    case 6:
                        System.out.println("Exiting the program. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a numeric value.");
            }
        }
        scanner.close();
    }
}