import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class LibrarySystem {

    static String[] bookTitles = new String[100];
    static int bookCount = 0;

    public static void main(String[] args) {
        System.out.println(new File(".").getAbsolutePath());
        System.out.println("Starting Library System...");
        
        loadBooksFromFile();
        System.out.println("Total books loaded: " + bookCount);
        
        saveBooksToFile(); 
    }

    public static void loadBooksFromFile() {
        try {
            File file = new File("books.txt.txt"); 
            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if (bookCount < bookTitles.length) {
                    bookTitles[bookCount] = line;
                    bookCount++;
                }
            }
            scanner.close(); 
            System.out.println("Success: Books loaded.");

        } catch (FileNotFoundException e) {
            try {
                 File file2 = new File("books.txt");
                 Scanner scanner2 = new Scanner(file2);
                 while (scanner2.hasNextLine()) {
                    String line = scanner2.nextLine();
                    if (bookCount < bookTitles.length) {
                        bookTitles[bookCount] = line;
                        bookCount++;
                    }
                 }
                 scanner2.close();
                 System.out.println("Success: Books loaded (Standard Name).");
            } catch (FileNotFoundException e2) {
                System.out.println("Error: books.txt not found!");
            }
        }
    }

    public static void saveBooksToFile() {
        try {
            FileWriter writer = new FileWriter("books.txt.txt"); 

            for (int i = 0; i < bookCount; i++) {
                writer.write(bookTitles[i] + "\n");
            }
            
            writer.close(); 
            System.out.println("Books saved successfully to file.");

        } catch (IOException e) {
            System.out.println("Error saving books: " + e.getMessage());
        }
    }
}