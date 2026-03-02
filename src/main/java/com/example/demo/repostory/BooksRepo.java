package com.example.demo.repostory;

import com.example.demo.model.Books;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BooksRepo extends JpaRepository<Books, Long> {
}
