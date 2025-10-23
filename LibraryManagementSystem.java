// Q1: Library Management System using OOPs

import java.util.Scanner;

// Book class to store book details
class Book {
    private int bookID;
    private String title;
    private String author;
    private boolean isAvailable;

    // Parameterized Constructor
    public Book(int bookID, String title, String author, boolean isAvailable) {
        this.bookID = bookID;
        this.title = title;
        this.author = author;
        this.isAvailable = isAvailable;
    }

    // Getters and Setters
    public int getBookID() {
        return bookID;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    // Display book details
    public void displayBook() {
        System.out.println("Book ID: " + bookID + " | Title: " + title + " | Author: " + author + " | Available: " + isAvailable);
    }
}

// Library class to manage collection of books
class Library {
    private Book[] books;
    private int count;

    public Library(int size) {
        books = new Book[size];
        count = 0;
    }

    // Add a new book
    public void addBook(Book book) {
        if (count < books.length) {
            books[count] = book;
            count++;
            System.out.println("Book added successfully!");
        } else {
            System.out.println("Library is full. Cannot add more books.");
        }
    }

    // Remove book by ID
    public void removeBook(int id) {
        for (int i = 0; i < count; i++) {
            if (books[i].getBookID() == id) {
                books[i] = books[count - 1]; // Replace with last book
                books[count - 1] = null;
                count--;
                System.out.println("Book removed successfully!");
                return;
            }
        }
        System.out.println("Book not found!");
    }

    // Search book by ID
    public void searchBook(int id) {
        for (int i = 0; i < count; i++) {
            if (books[i].getBookID() == id) {
                System.out.println("Book found:");
                books[i].displayBook();
                return;
            }
        }
        System.out.println("Book not found!");
    }

    // Display all books
    public void displayAllBooks() {
        if (count == 0) {
            System.out.println("No books in the library!");
            return;
        }
        System.out.println("\n--- Library Books ---");
        for (int i = 0; i < count; i++) {
            books[i].displayBook();
        }
    }
}

// Main class to interact with the user
public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library(10);

        while (true) {
            System.out.println("\nLibrary Menu:");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Search Book");
            System.out.println("4. Display All Books");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    System.out.print("Is Available (true/false): ");
                    boolean available = sc.nextBoolean();
                    Book book = new Book(id, title, author, available);
                    library.addBook(book);
                    break;

                case 2:
                    System.out.print("Enter Book ID to remove: ");
                    int removeId = sc.nextInt();
                    library.removeBook(removeId);
                    break;

                case 3:
                    System.out.print("Enter Book ID to search: ");
                    int searchId = sc.nextInt();
                    library.searchBook(searchId);
                    break;

                case 4:
                    library.displayAllBooks();
                    break;

                case 5:
                    System.out.println("Exiting Library System. Goodbye!");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}
