import java.util.Scanner;

class Book {
    private String bookId;
    private String title;
    private String author;
    private boolean issued;

    Book(String bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.issued = false;
    }

    String getBookId() {
        return bookId;
    }

    boolean isIssued() {
        return issued;
    }

    void issueBook() {
        issued = true;
    }

    void returnBook() {
        issued = false;
    }

    void displayBook() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Status: " + (issued ? "Issued" : "Available"));
        System.out.println("----------------------");
    }
}

class Library {
    private Book[] books = new Book[100];
    private int count = 0;

    void addBook(Book book) {
        books[count] = book;
        count++;
        System.out.println("Book added successfully!");
    }

    void viewBooks() {
        if (count == 0) {
            System.out.println("No books found.");
            return;
        }

        for (int i = 0; i < count; i++) {
            books[i].displayBook();
        }
    }

    void searchBook(String bookId) {
        for (int i = 0; i < count; i++) {
            if (books[i].getBookId().equalsIgnoreCase(bookId)) {
                books[i].displayBook();
                return;
            }
        }

        System.out.println("Book not found.");
    }

    void issueBook(String bookId) {
        for (int i = 0; i < count; i++) {
            if (books[i].getBookId().equalsIgnoreCase(bookId)) {
                if (books[i].isIssued()) {
                    System.out.println("Book is already issued.");
                } else {
                    books[i].issueBook();
                    System.out.println("Book issued successfully!");
                }
                return;
            }
        }

        System.out.println("Book not found.");
    }

    void returnBook(String bookId) {
        for (int i = 0; i < count; i++) {
            if (books[i].getBookId().equalsIgnoreCase(bookId)) {
                if (!books[i].isIssued()) {
                    System.out.println("Book was not issued.");
                } else {
                    books[i].returnBook();
                    System.out.println("Book returned successfully!");
                }
                return;
            }
        }

        System.out.println("Book not found.");
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        int choice;

        do {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    String bookId = sc.nextLine();

                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    Book book = new Book(bookId, title, author);
                    library.addBook(book);
                    break;

                case 2:
                    library.viewBooks();
                    break;

                case 3:
                    System.out.print("Enter Book ID to search: ");
                    String searchId = sc.nextLine();
                    library.searchBook(searchId);
                    break;

                case 4:
                    System.out.print("Enter Book ID to issue: ");
                    String issueId = sc.nextLine();
                    library.issueBook(issueId);
                    break;

                case 5:
                    System.out.print("Enter Book ID to return: ");
                    String returnId = sc.nextLine();
                    library.returnBook(returnId);
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}  
