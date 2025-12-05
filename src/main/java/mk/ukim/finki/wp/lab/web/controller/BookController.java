package mk.ukim.finki.wp.lab.web.controller;

import mk.ukim.finki.wp.lab.model.Author;
import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.service.AuthorService;
import mk.ukim.finki.wp.lab.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {
    private final BookService bookService;
    private final AuthorService authorService;

    public BookController(BookService bookService, AuthorService authorService) {
        this.bookService = bookService;
        this.authorService = authorService;
    }

    @GetMapping
    public String getBooksPage(@RequestParam(required = false) String error,
                               @RequestParam(required = false) String searchBarTitle,
                               @RequestParam(required = false) String searchBarRating,
                               Model model){
        if (error != null && !error.isEmpty()) {
            model.addAttribute("hasError", true);
            model.addAttribute("error", error);
        } else {
            model.addAttribute("hasError", false);
        }
        List<Book> books;
        int rating = 0;

        if(searchBarRating != null && searchBarTitle != null && !searchBarTitle.isEmpty() && !searchBarRating.isEmpty()){
            try {
                rating = Integer.parseInt(searchBarRating);
            } catch (NumberFormatException e) {
                rating = 0;
            }
            books = bookService.searchBooks(searchBarTitle, (double) rating);
        }else{
            books=bookService.listAll();
        }

        model.addAttribute("books", books);

        return "listBooks";
    }

    @GetMapping("/add")
    public String getAddBookPage(Model model){
        model.addAttribute("authors", authorService.findAll());
        model.addAttribute("book", new Book());
        model.addAttribute("formAction", "/books/add");
        return "book-form";
    }

    @PostMapping("/add")
    public String saveBook(@RequestParam String title,
                           @RequestParam String genre,
                           @RequestParam Double averageRating,
                           @RequestParam Long authorId){
        Author author = authorService.findById(authorId);
        Book book = new Book(title,genre,averageRating,author);
        bookService.save(book);
        return "redirect:/books";
    }

    @GetMapping("/edit/{bookId}")
    public String getEditBookPage(@PathVariable Long bookId, Model model){
        if(bookId == null){
            model.addAttribute("hasError", true);
            model.addAttribute("error", "BookNotFound");
            return "redirect:/books";
        }

        Book book = bookService.findById(bookId);
        model.addAttribute("book", book);
        model.addAttribute("authors", authorService.findAll());
        model.addAttribute("formAction", "/books/edit/" + book.getId());
        return "book-form";
    }

    @PostMapping("/edit/{bookId}")
    public String editBook(@PathVariable Long bookId,
                           @RequestParam String title,
                           @RequestParam String genre,
                           @RequestParam Double averageRating,
                           @RequestParam Long authorId){
        Book book = bookService.findById(bookId);
        book.setTitle(title);
        book.setGenre(genre);
        book.setAverageRating(averageRating);
        book.setAuthor(authorService.findById(authorId));
        bookService.save(book);

        return "redirect:/books";
    }

    @PostMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id){
        bookService.deleteById(id);

        return "redirect:/books";
    }
}
