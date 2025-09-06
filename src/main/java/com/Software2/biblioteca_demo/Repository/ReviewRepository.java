package com.Software2.biblioteca_demo.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import com.Software2.biblioteca_demo.Entity.Review;
public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByBookId(Long bookId);
}

