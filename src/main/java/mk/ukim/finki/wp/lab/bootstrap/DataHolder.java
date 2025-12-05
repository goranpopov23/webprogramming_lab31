package mk.ukim.finki.wp.lab.bootstrap;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.Author;
import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.model.BookReservation;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DataHolder {
    public static List<Book> books = new ArrayList<>();
    public static List<BookReservation> reservations = new ArrayList<>();
    public static List<Author> authors = new ArrayList<>();

    @PostConstruct
    public void init(){
        authors.add(new Author("Goran", "Popov", "Macedonia", "An author from Valandovo."));
        authors.add(new Author("Jack", "Nicholson", "Virginia", "Author from the United States, mostly known for his horror books."));
        authors.add(new Author("Zhen Wu Chow", "Kawasaki", "Japan", "A Japanese author mostly known for karate books."));

        books.add(new Book("The Hobbit", "Fantasy", 4.7, authors.get(0)));
        books.add(new Book("1984", "Dystopian", 4.6, authors.get(1)));
        books.add(new Book("To Kill a Mockingbird", "Classic", 4.8, authors.get(2)));
        books.add(new Book("Pride and Prejudice", "Romance", 4.5, authors.get(1)));
        books.add(new Book("The Da Vinci Code", "Thriller", 4.2, authors.get(2)));
        books.add(new Book("Harry Potter and the Sorcerer's Stone", "Fantasy", 4.9, authors.get(0)));
        books.add(new Book("The Great Gatsby", "Classic", 4.3, authors.get(0)));
        books.add(new Book("Moby Dick", "Adventure", 4.0, authors.get(2)));
        books.add(new Book("The Catcher in the Rye", "Classic", 4.1, authors.get(1)));
        books.add(new Book("The Hunger Games", "Dystopian", 4.4, authors.get(2)));
    }
}
