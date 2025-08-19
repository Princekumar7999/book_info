import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class BookAnalyzer {
    
    public static int getTotalBooksByAuthor(String authorName, List<Book> books) {
        int count = 0;
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(authorName)) {
                count++;
            }
        }
        return count;
    }
    
    public static Set<String> getAllAuthors(List<Book> books) {
        Set<String> authors = new HashSet<String>();
        for (Book book : books) {
            authors.add(book.getAuthor());
        }
        return authors;
    }
    
    public static List<String> getBooksByAuthor(String authorName, List<Book> books) {
        List<String> bookTitles = new ArrayList<String>();
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(authorName)) {
                bookTitles.add(book.getTitle());
            }
        }
        return bookTitles;
    }
    
    public static List<Book> getBooksByRating(double rating, List<Book> books) {
        List<Book> filteredBooks = new ArrayList<Book>();
        for (Book book : books) {
            if (book.getUserRating() == rating) {
                filteredBooks.add(book);
            }
        }
        return filteredBooks;
    }
    
    public static List<String> getBookPricesByAuthor(String authorName, List<Book> books) {
        List<String> bookPrices = new ArrayList<String>();
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(authorName)) {
                bookPrices.add(book.getTitle() + " - $" + book.getPrice());
            }
        }
        return bookPrices;
    }
    
    public static void printAllAuthors(Set<String> authors) {
        System.out.println("All Authors in the Dataset:");
        System.out.println("===========================");
        for (String author : authors) {
            System.out.println("- " + author);
        }
        System.out.println("Total authors: " + authors.size());
        System.out.println();
    }
    
    public static void printBooksByAuthor(List<String> bookTitles, String authorName) {
        System.out.println("Books by " + authorName + ":");
        System.out.println("================================");
        if (bookTitles.isEmpty()) {
            System.out.println("No books found by this author.");
        } else {
            for (int i = 0; i < bookTitles.size(); i++) {
                System.out.println((i + 1) + ". " + bookTitles.get(i));
            }
        }
        System.out.println();
    }
    
    public static void printBooksByRating(List<Book> books, double rating) {
        System.out.println("Books with rating " + rating + ":");
        System.out.println("==================================");
        if (books.isEmpty()) {
            System.out.println("No books found with this rating.");
        } else {
            for (Book book : books) {
                System.out.println("- " + book.getTitle() + " by " + book.getAuthor());
            }
        }
        System.out.println();
    }
    
    public static void printBookPricesByAuthor(List<String> bookPrices, String authorName) {
        System.out.println("Books and Prices by " + authorName + ":");
        System.out.println("=========================================");
        if (bookPrices.isEmpty()) {
            System.out.println("No books found by this author.");
        } else {
            for (String bookPrice : bookPrices) {
                System.out.println("- " + bookPrice);
            }
        }
        System.out.println();
    }
}