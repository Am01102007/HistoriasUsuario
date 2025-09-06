package com.Software2.biblioteca_demo.Controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.Software2.biblioteca_demo.Entity.Book;
import com.Software2.biblioteca_demo.Entity.Rating;
import com.Software2.biblioteca_demo.Entity.Review;
import com.Software2.biblioteca_demo.Repository.BookRepository;
import com.Software2.biblioteca_demo.Repository.RatingRepository;
import com.Software2.biblioteca_demo.Repository.ReviewRepository;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookRepository bookRepo;
    private final RatingRepository ratingRepo;
    private final ReviewRepository reviewRepo;

    public BookController(BookRepository bookRepo, RatingRepository ratingRepo, ReviewRepository reviewRepo) {
        this.bookRepo = bookRepo;
        this.ratingRepo = ratingRepo;
        this.reviewRepo = reviewRepo;
    }

    // CRUD
    @PostMapping
    public Book createBook(@RequestBody Book book) {
        return bookRepo.save(book);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBook(@PathVariable Long id) {
        return bookRepo.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book book) {
        return bookRepo.findById(id).map(b -> {
            b.setTitle(book.getTitle());
            b.setAuthor(book.getAuthor());
            b.setIsbn(book.getIsbn());
            return ResponseEntity.ok(bookRepo.save(b));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        return bookRepo.findById(id).map(b -> {
            bookRepo.delete(b);
            return ResponseEntity.ok().<Void>build();
        }).orElse(ResponseEntity.notFound().build());
    }

    // Buscar por ISBN
    @GetMapping("/isbn/{isbn}")
    public List<Book> searchByIsbn(@PathVariable String isbn) {
        return bookRepo.findByIsbn(isbn);
    }

    // Buscar por autor
    @GetMapping("/author/{author}")
    public List<Book> searchByAuthor(@PathVariable String author) {
        return bookRepo.findByAuthorContainingIgnoreCase(author);
    }

    // Buscar por frase en título
    @GetMapping("/title/{title}")
    public List<Book> searchByTitle(@PathVariable String title) {
        return bookRepo.findByTitleContainingIgnoreCase(title);
    }

    // Ranking
    @PostMapping("/{id}/ratings")
    public ResponseEntity<Rating> addRating(@PathVariable Long id, @RequestBody Rating rating) {
        return bookRepo.findById(id).map(book -> {
            rating.setBook(book);
            return ResponseEntity.ok(ratingRepo.save(rating));
        }).orElse(ResponseEntity.notFound().build());
    }

    // Review
    @PostMapping("/{id}/reviews")
    public ResponseEntity<Review> addReview(@PathVariable Long id, @RequestBody Review review) {
        return bookRepo.findById(id).map(book -> {
            review.setBook(book);
            return ResponseEntity.ok(reviewRepo.save(review));
        }).orElse(ResponseEntity.notFound().build());
    }
}

