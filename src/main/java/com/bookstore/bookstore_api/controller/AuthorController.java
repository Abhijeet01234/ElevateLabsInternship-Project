package com.bookstore.bookstore_api.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.bookstore.bookstore_api.model.Author;
import com.bookstore.bookstore_api.repository.AuthorRepository;

// @RestController combines @Controller and @ResponseBody, making it a REST-friendly component
@RestController
// @RequestMapping sets a base URL path for all methods in this controller
@RequestMapping("/api/authors")
public class AuthorController {

    private final AuthorRepository authorRepository;

    // We use constructor injection to get an instance of our repository
    @Autowired
    public AuthorController(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    // GET all authors: http://localhost:8080/api/authors
    @GetMapping
    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    // GET an author by ID: http://localhost:8080/api/authors/1
    @GetMapping("/{id}")
    public ResponseEntity<Author> getAuthorById(@PathVariable Long id) {
        Optional<Author> author = authorRepository.findById(id);
        return author.map(ResponseEntity::ok)
                     .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // CREATE a new author
    // POST request with JSON data in the body
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Author createAuthor(@RequestBody Author author) {
        return authorRepository.save(author);
    }

    // UPDATE an existing author
    // PUT request to update a specific author
    @PutMapping("/{id}")
    public ResponseEntity<Author> updateAuthor(@PathVariable Long id, @RequestBody Author authorDetails) {
        Optional<Author> authorOptional = authorRepository.findById(id);
        if (authorOptional.isPresent()) {
            Author existingAuthor = authorOptional.get();
            existingAuthor.setFirstName(authorDetails.getFirstName());
            existingAuthor.setLastName(authorDetails.getLastName());
            return ResponseEntity.ok(authorRepository.save(existingAuthor));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE an author
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAuthor(@PathVariable Long id) {
        if (authorRepository.existsById(id)) {
            authorRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}