package javaapplication22;

import javax.swing.JOptionPane;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class javaapplication22 { 
    private static String[] books = new String[100];       
    private static int bookCount = 0;                      
    private static final String FILENAME = "books.txt"; 
    
      public static void main(String[] args) {
        
        loadBooks();
        showMenu();
    }

    private static void loadBooks() {
        try {
            Scanner fileScanner = new Scanner(new File(FILENAME));
            
            while (fileScanner.hasNextLine() && bookCount < books.length) {
                books[bookCount] = fileScanner.nextLine();
                bookCount++;
            }
            fileScanner.close();
            
            JOptionPane.showMessageDialog(null, 
                "Loaded " + bookCount + " books successfully.", 
                "Data Loading", 
                JOptionPane.INFORMATION_MESSAGE);

        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, 
                "Error: File " + FILENAME + " not found. Starting with an empty library.", 
                "File Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void showMenu() {
        int choice = 0;
        
        String menuText = "==== Library Menu ====\n" +
                          "1. Display All Books\n" +
                          "2. Add New Book\n" +
                          "3. Search for a Book\n" +
                          "4. Remove a Book\n" +
                          "5. Show Total Books\n" +
                          "6. Save and Exit\n\n" +
                          "Choose an option (1-6):";

        while (choice != 6) {
            
            String input = JOptionPane.showInputDialog(null, 
                menuText, 
                "Library Management System", 
                JOptionPane.QUESTION_MESSAGE);
            
            if (input == null) {
                choice = 6; 
            } else {
                try {
                    choice = Integer.parseInt(input.trim()); 
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, 
                        "Invalid input. Please enter a number between 1 and 6.", 
                        "Input Error", 
                        JOptionPane.ERROR_MESSAGE);
                    continue; 
                }
            }

            switch (choice) {
                case 1:
                     if (bookCount == 0) {
            JOptionPane.showMessageDialog(null, "The library is currently empty.", "Display Books", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("==== Books List (Total: ").append(bookCount).append(") ====\n");
        
        for (int i = 0; i < bookCount; i++) {
            sb.append(i + 1).append(". ").append(books[i]).append("\n");
        }
        
                    break;
                case 2:
                    addBook();
                    break;
                case 3:
                    searchBook();
                    break;
                case 4:
                    removeBook();
                    break;
                case 5:
                    countBooks();
                    break;
                case 6:
                    saveAndExit(); 
                    break;
                default:
                    JOptionPane.showMessageDialog(null, 
                        "Invalid choice. Please enter a number between 1 and 6.", 
                        "Choice Error", 
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

   

    private static void addBook() {
        if (bookCount >= books.length) {
            JOptionPane.showMessageDialog(null, "Sorry, cannot add more. Maximum capacity reached.", "Add Book", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String newTitle = JOptionPane.showInputDialog(null, 
            "Enter the new book title:", 
            "Add Book", 
            JOptionPane.QUESTION_MESSAGE);
        
        if (newTitle != null && !newTitle.trim().isEmpty()) {
            books[bookCount] = newTitle.trim(); 
            bookCount++;
            JOptionPane.showMessageDialog(null, "Book added successfully.", "Add Book", JOptionPane.INFORMATION_MESSAGE);
        } else if (newTitle != null) {
            JOptionPane.showMessageDialog(null, "No title entered.", "Add Book", JOptionPane.WARNING_MESSAGE);
        }
    }

    private static void searchBook() {
        String searchTitle = JOptionPane.showInputDialog(null, 
            "Enter book title to search (exact match):", 
            "Search Book", 
            JOptionPane.QUESTION_MESSAGE);
        
        if (searchTitle == null || searchTitle.trim().isEmpty()) { return; }

        boolean found = false;
        searchTitle = searchTitle.trim();

        for (int i = 0; i < bookCount; i++) {
            if (books[i].equalsIgnoreCase(searchTitle)) { 
                JOptionPane.showMessageDialog(null, 
                    "✅ Book found at index #" + (i + 1), 
                    "Search Results", 
                    JOptionPane.INFORMATION_MESSAGE);
                found = true;
                break;
            }
        }

        if (!found) {
            JOptionPane.showMessageDialog(null, 
                "❌ Book not found.", 
                "Search Results", 
                JOptionPane.WARNING_MESSAGE);
        }
    }

    private static void removeBook() {
        if (bookCount == 0) {
             JOptionPane.showMessageDialog(null, "Library is empty.", "Remove Book", JOptionPane.WARNING_MESSAGE);
            return;
        }

        
        String input = JOptionPane.showInputDialog(null, 
            "Enter book number (as displayed) to remove:", 
            "Remove Book", 
            JOptionPane.QUESTION_MESSAGE);

        if (input == null) { return; }

        try {
            int indexToRemove = Integer.parseInt(input.trim()) - 1; 

            if (indexToRemove >= 0 && indexToRemove < bookCount) {
                String removedTitle = books[indexToRemove];

                for (int i = indexToRemove; i < bookCount - 1; i++) {
                    books[i] = books[i + 1];
                }

                books[bookCount - 1] = null; 
                bookCount--;

                JOptionPane.showMessageDialog(null, "Book removed: \"" + removedTitle + "\" successfully.", "Remove Book", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Invalid book number.", "Removal Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid input. Please enter a number.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void countBooks() {
        JOptionPane.showMessageDialog(null, 
            "Total number of books is: " + bookCount, 
            "Total Books", 
            JOptionPane.INFORMATION_MESSAGE);
    }

    private static void saveAndExit() {
        try {
            PrintWriter writer = new PrintWriter(FILENAME);
            
            for (int i = 0; i < bookCount; i++) {
                writer.println(books[i]);
            }
            
            writer.close();
            
            JOptionPane.showMessageDialog(null, 
                "Data saved successfully to " + FILENAME + " and program exiting.", 
                "Save and Exit", 
                JOptionPane.INFORMATION_MESSAGE);

        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Error: Could not save data.", "Save Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    
    
}