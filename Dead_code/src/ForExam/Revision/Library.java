package ForExam.Revision;
import java.util.ArrayList;

public class Library {
String nameofLibr;
String address;
 ArrayList<Book> books;

    public Library(String nameofLibr, String address, ArrayList<Book> books) {
        this.nameofLibr = nameofLibr;
        this.address = address;
        this.books = books;
    }

    public  void addBooks(Book book) {
        books.add(book);
    }
    public void displayBooks() {
        System.out.println("Library: " + nameofLibr);
        for (Book b : books) {
            System.out.println("- " + b.getTitle());
        }
    }


}
