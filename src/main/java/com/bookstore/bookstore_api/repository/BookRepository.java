package com.bookstore.bookstore_api.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bookstore.bookstore_api.model.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    // This method will automatically find books where the title contains the search term.
    // The `Pageable` parameter allows us to paginate and sort the results.
    Page<Book> findByTitleContainingIgnoreCase(String title, Pageable pageable);
}