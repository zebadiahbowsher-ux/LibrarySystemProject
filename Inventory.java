import java.util.ArrayList;

public class Inventory {
    private ArrayList<Book> mainInventory = new ArrayList<>();
    private ArrayList<Book> lendingInventory = new ArrayList<>();

    public void addBook(Book book) {
        mainInventory.add(book);
        System.out.println("Book added to the library.");
    }

    public void borrowBook(int id) {
        Book foundBook = null;
        for (Book b : mainInventory) {
            if (b.getId() == id) {
                foundBook = b;
                break;
            }
        }

        if (foundBook != null) {
            mainInventory.remove(foundBook);
            lendingInventory.add(foundBook);
            System.out.println("Book successfully borrowed.");
        } else {
            System.out.println("Error: Book not found or already borrowed.");
        }
    }

    public void returnBook(int id) {
        Book foundBook = null;
        for (Book b : lendingInventory) {
            if (b.getId() == id) {
                foundBook = b;
                break;
            }
        }

        if (foundBook != null) {
            lendingInventory.remove(foundBook);
            mainInventory.add(foundBook);
            System.out.println("Book successfully returned.");
        } else {
            System.out.println("Error: This book is not in the lending list.");
        }
    }

    public void searchByTitle(String title) {
        boolean found = false;
        for (Book b : mainInventory) {
            if (b.getTitle().toLowerCase().contains(title.toLowerCase())) {
                b.printBookInfo();
                found = true;
            }
        }
        if (!found) System.out.println("No matching book found.");
    }

    public void printAll() {
        if (mainInventory.isEmpty()) {
            System.out.println("The library is currently empty.");
        } else {
            for (Book b : mainInventory) {
                b.printBookInfo();
            }
        }
    }
}