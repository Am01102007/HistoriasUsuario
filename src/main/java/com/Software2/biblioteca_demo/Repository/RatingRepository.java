package com.Software2.biblioteca_demo.Repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.Software2.biblioteca_demo.Entity.Rating;

public interface RatingRepository extends JpaRepository<Rating, Long> {
    List<Rating> findByBookId(Long bookId);
}
