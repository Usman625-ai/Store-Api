package com.usman.repository;

import com.usman.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    // Bonus: Search by title (case-insensitive)
    List<Book> findByTitleContainingIgnoreCase(String title);

    // Bonus: Search by author
    List<Book> findByAuthorContainingIgnoreCase(String author);

    // Check if ISBN exists
    boolean existsByIsbn(String isbn);

    // Bonus: Pagination and sorting - handled by Pageable in service
}
