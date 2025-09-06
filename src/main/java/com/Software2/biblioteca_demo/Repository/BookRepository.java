package com.Software2.biblioteca_demo.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.Software2.biblioteca_demo.Entity.Book;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByIsbn(String isbn);
    List<Book> findByAuthorContainingIgnoreCase(String author);
    List<Book> findByTitleContainingIgnoreCase(String title);
}
