package com.tejal.bms;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final BookDAO dao = new BookDAO();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        System.out.println("=================================================");
        System.out.println("   BOOK MANAGEMENT SYSTEM  (Java + JDBC + MySQL)");
        System.out.println("=================================================");

        while (running) {
            printMenu();
            int choice = readInt("Enter choice: ");

            try {
                switch (choice) {
                    case 1 -> addBook();
                    case 2 -> displayBooks();
                    case 3 -> updateBook();
                    case 4 -> deleteBook();
                    case 5 -> searchBooks();
                    case 6 -> {
                        running = false;
                        System.out.println("Exiting... Goodbye!");
                    }
                    default -> System.out.println("Invalid choice. Please select 1-6.");
                }
            } catch (Exception e) {
                System.out.println("Something went wrong: " + e.getMessage());
            }
        }
        DBConnection.closeConnection();
        sc.close();
    }

    private static void printMenu() {
        System.out.println("\n---------------- MENU ----------------");
        System.out.println("1. Add Book");
        System.out.println("2. Display All Books (sorted)");
        System.out.println("3. Update Book");
        System.out.println("4. Delete Book");
        System.out.println("5. Search Book");
        System.out.println("6. Exit");
        System.out.println("---------------------------------------");
    }

    private static void addBook() {
        System.out.println("\n-- Add New Book --");
        String title = readString("Title: ");
        String author = readString("Author: ");
        String genre = readString("Genre: ");
        int qty = readInt("Quantity: ");
        double price = readDouble("Price: ");

        Book book = new Book(0, title, author, genre, qty, price);
        if (dao.addBook(book)) {
            System.out.println("Book added successfully.");
        } else {
            System.out.println("Failed to add book.");
        }
    }

    private static void displayBooks() {
        System.out.println("\nSort by: 1) ID  2) Title  3) Author  4) Price  5) Quantity");
        int sortChoice = readInt("Enter choice: ");
        String sortBy = switch (sortChoice) {
            case 2 -> "title";
            case 3 -> "author";
            case 4 -> "price";
            case 5 -> "quantity";
            default -> "id";
        };

        List<Book> books = dao.getAllBooks(sortBy);
        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }
        System.out.println("\n" + String.format("%-4s %-25s %-20s %-12s %-6s %-10s",
                "ID", "Title", "Author", "Genre", "Qty", "Price"));
        System.out.println("-".repeat(80));
        for (Book b : books) {
            System.out.println(b);
        }
    }

    private static void updateBook() {
        int id = readInt("Enter Book ID to update: ");
        System.out.println("Enter new details:");
        String title = readString("Title: ");
        String author = readString("Author: ");
        String genre = readString("Genre: ");
        int qty = readInt("Quantity: ");
        double price = readDouble("Price: ");

        Book book = new Book(id, title, author, genre, qty, price);
        if (dao.updateBook(book)) {
            System.out.println("Book updated successfully.");
        } else {
            System.out.println("Update failed. Check that the Book ID exists.");
        }
    }

    private static void deleteBook() {
        int id = readInt("Enter Book ID to delete: ");
        if (dao.deleteBook(id)) {
            System.out.println("Book deleted successfully.");
        } else {
            System.out.println("Delete failed. Check that the Book ID exists.");
        }
    }

    private static void searchBooks() {
        String keyword = readString("Enter title / author / genre to search: ");
        List<Book> results = dao.searchBooks(keyword);
        if (results.isEmpty()) {
            System.out.println("No matching books found.");
            return;
        }
        System.out.println("\n" + String.format("%-4s %-25s %-20s %-12s %-6s %-10s",
                "ID", "Title", "Author", "Genre", "Qty", "Price"));
        System.out.println("-".repeat(80));
        for (Book b : results) {
            System.out.println(b);
        }
    }

    // ---- input helpers with basic validation (Exception Handling) ----
    private static String readString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid price (number).");
            }
        }
    }
}
