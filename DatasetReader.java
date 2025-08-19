import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DatasetReader {
    
    public static List<Book> readDataset(String fileName) {
        List<Book> books = new ArrayList<Book>();
        String line;
        boolean isFirstLine = true;
        
        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            while ((line = br.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }
                
                Book book = parseBookFromLine(line);
                if (book != null) {
                    books.add(book);
                }
            }
            br.close();
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        
        return books;
    }
    
    private static Book parseBookFromLine(String line) {
        try {
            String[] fields = line.split(",");
            
            if (fields.length < 7) {
                System.err.println("Malformed line: " + line);
                return null;
            }
            
            String title = fields[0].trim();
            String author = fields[1].trim();
            double userRating = Double.parseDouble(fields[2].trim());
            int reviews = Integer.parseInt(fields[3].trim());
            double price = Double.parseDouble(fields[4].trim());
            int year = Integer.parseInt(fields[5].trim());
            String genre = fields[6].trim();
            
            return new Book(title, author, userRating, reviews, price, year, genre);
            
        } catch (NumberFormatException e) {
            System.err.println("Error parsing line: " + line);
            return null;
        }
    }
}