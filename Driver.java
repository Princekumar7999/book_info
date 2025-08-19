import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Driver {
    
    public static void main(String[] args) {
        String fileName = "data.csv";
        List<Book> books = DatasetReader.readDataset(fileName);
        
        if (books.isEmpty()) {
            System.out.println("No books were loaded. Please check if the file '" + fileName + "' exists.");
            return;
        }
        
        System.out.println("Successfully loaded " + books.size() + " books from the dataset.");
        System.out.println("=======================================================\n");
        
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            displayMenu();
            int choice = getChoice(scanner);
            
            switch (choice) {
                case 1:
                    handleTotalBooksByAuthor(scanner, books);
                    break;
                case 2:
                    handleAllAuthors(books);
                    break;
                case 3:
                    handleBooksByAuthor(scanner, books);
                    break;
                case 4:
                    handleBooksByRating(scanner, books);
                    break;
                case 5:
                    handleBookPricesByAuthor(scanner, books);
                    break;
                case 6:
                    showSampleBooks(books);
                    break;
                case 7:
                    System.out.println("Thank you for using the Book Analyzer!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.\n");
            }
        }
    }
    
    private static void displayMenu() {
        System.out.println("========== AMAZON BESTSELLING BOOKS ANALYZER ==========");
        System.out.println("1. Get total number of books by an author");
        System.out.println("2. Show all authors in the dataset");
        System.out.println("3. Show all books by an author");
        System.out.println("4. Show books by user rating");
        System.out.println("5. Show book prices by an author");
        System.out.println("6. Show sample books from dataset");
        System.out.println("7. Exit");
        System.out.print("Enter your choice (1-7): ");
    }
    
    private static int getChoice(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private static void handleTotalBooksByAuthor(Scanner scanner, List<Book> books) {
        System.out.print("Enter author name: ");
        String authorName = scanner.nextLine().trim();
        
        int totalBooks = BookAnalyzer.getTotalBooksByAuthor(authorName, books);
        System.out.println("\nTotal books by " + authorName + ": " + totalBooks);
        System.out.println();
    }
    
    private static void handleAllAuthors(List<Book> books) {
        Set<String> authors = BookAnalyzer.getAllAuthors(books);
        BookAnalyzer.printAllAuthors(authors);
    }
    
    private static void handleBooksByAuthor(Scanner scanner, List<Book> books) {
        System.out.print("Enter author name: ");
        String authorName = scanner.nextLine().trim();
        
        List<String> bookTitles = BookAnalyzer.getBooksByAuthor(authorName, books);
        BookAnalyzer.printBooksByAuthor(bookTitles, authorName);
    }
    
    private static void handleBooksByRating(Scanner scanner, List<Book> books) {
        System.out.print("Enter user rating (e.g., 4.7): ");
        try {
            double rating = Double.parseDouble(scanner.nextLine().trim());
            List<Book> filteredBooks = BookAnalyzer.getBooksByRating(rating, books);
            BookAnalyzer.printBooksByRating(filteredBooks, rating);
        } catch (NumberFormatException e) {
            System.out.println("Invalid rating format. Please enter a valid number.\n");
        }
    }
    
    private static void handleBookPricesByAuthor(Scanner scanner, List<Book> books) {
        System.out.print("Enter author name: ");
        String authorName = scanner.nextLine().trim();
        
        List<String> bookPrices = BookAnalyzer.getBookPricesByAuthor(authorName, books);
        BookAnalyzer.printBookPricesByAuthor(bookPrices, authorName);
    }
    
    private static void showSampleBooks(List<Book> books) {
        System.out.println("Sample Books from Dataset:");
        System.out.println("==========================");
        
        int count = Math.min(5, books.size());
        for (int i = 0; i < count; i++) {
            books.get(i).printDetails();
        }
    }
}