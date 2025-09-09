package com.bookstore.bookstore_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bookstore.bookstore_api.model.Author;

// @Repository tells Spring this is a repository component
@Repository
// We extend JpaRepository, specifying our Entity (Author) and the type of its ID (Long)
public interface AuthorRepository extends JpaRepository<Author, Long> {
}