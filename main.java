/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */



import java.util.Scanner;

    

public class main {
    static Book[] books = new Book[100];
    static int count = 0;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice = -1;
        do {
            try {
                System.out.println("::: Library Book Borrowing System :::");
                System.out.println("1. Add Borrowable Book");
                System.out.println("2. Add Reference Book");
                System.out.println("3. View All Books");
                System.out.println("4. Search Book by Title");
                System.out.println("5. Search Book by Author");
                System.out.println("6. Search Book by Category");
                System.out.println("7. Borrow a Book");
                System.out.println("8. Return a Book");
                System.out.println("9. Generate Report");
                System.out.println("10. Sort Books by Title");
                System.out.println("11. Sort Books by Year");
                System.out.println("12. Update Book Information");
                System.out.println("13. Delete Book");
                System.out.println("0. Exit");
                System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: 
                    addBorrowableBook(); 
                    break;
                case 2:
                    addReferenceBook(); 
                    break;
                case 3: 
                    viewBooks(); 
                    break;
                case 4: 
                    searchByTitle(); 
                    break;
                case 5: 
                    searchByAuthor(); 
                    break;
                case 6: 
                    searchByCategory(); 
                    break;
                case 7: 
                    borrowBook(); 
                    break;
                case 8: 
                    returnBook(); 
                    break;
                case 9: 
                    generateReport(); 
                    break;
                case 10: 
                    sortByTitle();
                    break;
                case 11: 
                    sortByYear(); 
                    break;
                case 12: 
                    updateBook(); 
                    break;
                case 13: 
                    deleteBook(); 
                    break;
                case 0: 
                    System.out.println("Exiting system..."); 
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
          } catch (Exception e) {
            System.out.println("Invalid input! Please enter again.");
            sc.nextLine();
            System.out.println();
        }
    } while (choice != 0);
}
//To add books
    
    static void addBorrowableBook() {
        books[count++] = readBookDetails(true);
        System.out.println("Borrowable book added.\n");
    }

    static void addReferenceBook() {
        books[count++] = readBookDetails(false);
        System.out.println("Reference book added.\n");
    }

    static Book readBookDetails(boolean isBorrowable) {
        System.out.print("Book ID: ");
        int id = sc.nextInt(); sc.nextLine();

        System.out.print("Title: ");
        String title = sc.nextLine();

        System.out.print("Author: ");
        String author = sc.nextLine();

        System.out.print("Year Published: ");
        int year = sc.nextInt(); sc.nextLine();

        if (isBorrowable) {
            System.out.print("Borrow Duration (days): ");
            int days = sc.nextInt();
            return new BorrowableBook(id, title, author, year, true, days);
        } else {
            System.out.print("Category: ");
            String category = sc.nextLine();
            System.out.print("Shelf Number: ");
            int shelf = sc.nextInt();
            return new ReferenceBook(id, title, author, year, true, category, shelf);
        }
    }

//To view books
    static void viewBooks() {
        for (int i = 0; i < count; i++) {
            if (books[i] != null) {
                System.out.println("----------------------");
                if (books[i] instanceof BorrowableBook) {
                System.out.println("Book Type: Borrowable Book");
            } else if (books[i] instanceof ReferenceBook) {
                System.out.println("Book Type: Reference Book");
            }
                books[i].displayInfo();
            }
        }
    }

//To search by title, author or category
    static void searchByTitle() {
        System.out.print("Enter title: ");
        String search = sc.nextLine();

        for (int i = 0; i < count; i++) {
            if (books[i].getTitle().equalsIgnoreCase(search)) {
                books[i].displayInfo();
                return;
            }
        }
        System.out.println("Book not found.");
    }

    static void searchByAuthor() {
        System.out.print("Enter author: ");
        String search = sc.nextLine();
        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (books[i].getAuthor().equalsIgnoreCase(search)) {
                books[i].displayInfo();
                found = true;
            }
        }
        if (!found) System.out.println("No books found.");
    }

    static void searchByCategory() {
        System.out.print("Enter category: ");
        String search = sc.nextLine();
        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (books[i] instanceof ReferenceBook) {
                ReferenceBook rb = (ReferenceBook) books[i];
                if (rb.getCategory().equalsIgnoreCase(search)) {
                    rb.displayInfo();
                    found = true;
                }
            }
        }
        if (!found) System.out.println("No books found.");
    }

//To borrow or return a book
    static void borrowBook() { updateBorrowStatus(true); }
    static void returnBook() { updateBorrowStatus(false); }

    static void updateBorrowStatus(boolean borrow) {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (books[i] instanceof BorrowableBook) {
                BorrowableBook bb = (BorrowableBook) books[i];
                if (bb.getBookId() == id) {
                    if (borrow && !bb.getisBorrowed()) {
                        bb.setisBorrowed(true);
                        System.out.println("Book borrowed.");
                    } else if (!borrow && bb.getisBorrowed()) {
                        bb.setisBorrowed(false);
                        System.out.println("Book returned.");
                    } else {
                        System.out.println("Action not allowed.");
                    }
                    return;
                }
            }
        }
        System.out.println("Borrowable book not found.");
    }

//To generate a report
    static void generateReport() {
        int available = 0, borrowed = 0;

        for (int i = 0; i < count; i++) {
            if (books[i] instanceof BorrowableBook) {
                BorrowableBook bb = (BorrowableBook) books[i];
                if (bb.getisBorrowed()) borrowed++;
                else available++;
            }
        }

        System.out.println("Available Books: " + available);
        System.out.println("Borrowed Books: " + borrowed + "\n");
    }

//To sort
    static void sortByTitle() {
        for (int i = 0; i < count - 1; i++) {
            for (int j = i + 1; j < count; j++) {
                if (books[i] != null && books[j] != null && books[i].getTitle() != null 
                && books[j].getTitle() != null 
                && books[i].getTitle().compareToIgnoreCase(books[j].getTitle()) > 0) {
                    Book temp = books[i];
                    books[i] = books[j];
                    books[j] = temp;
                }
            }
        }
        System.out.println("Sorted by title.\n");
    }

    static void sortByYear() {
        for (int i = 0; i < count - 1; i++) {
            for (int j = i + 1; j < count; j++) {
                if (books[i] != null && books[j] != null) {
                    if (books[i].getYearPublished() > books[j].getYearPublished()) {
                        Book temp = books[i];
                        books[i] = books[j];
                        books[j] = temp;
                    }
                }
            }
        }
        System.out.println("Sorted by year.\n");
    }

//To update details or modify them
    static void updateBook() {
    System.out.print("Enter Book ID to update: ");
    int id = sc.nextInt();
    sc.nextLine();

    for (int i = 0; i < count; i++) {
        if (books[i].getBookId() == id) {

            System.out.print("New Title: ");
            books[i].title = sc.nextLine();

            System.out.print("New Author: ");
            books[i].author = sc.nextLine();

            System.out.print("New Year Published: ");
            books[i].yearPublished = sc.nextInt();

            System.out.println("Book information updated.\n");
            return;
        }
    }
    System.out.println("Book not found.\n");
}

//To delete a book 
static void deleteBook() {
    System.out.print("Enter Book ID to delete: ");
    int id = sc.nextInt();

    for (int i = 0; i < count; i++) {
        if (books[i].getBookId() == id) {

            for (int j = i; j < count - 1; j++) {
                books[j] = books[j + 1];
            }
            books[count - 1] = null;
            count--;

            System.out.println("Book deleted successfully.\n");
            return;
        }
    }
    System.out.println("Book not found.\n");
}
}







