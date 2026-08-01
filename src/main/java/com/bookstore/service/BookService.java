package com.bookstore.service;

import com.bookstore.entity.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface BookService {
    List<Book> getAllBooks();
    void saveBook(Book book);
    Optional<Book> getBookById(Long id);
    void deleteBookById(Long id);
    Page<Book> findPaginated(int pageNo, int pageSize, String sortField, String sortDir);
    Page<Book> searchBooks(String keyword, int pageNo, int pageSize, String sortField, String sortDir);
    Page<Book> getBooksByCategory(Long categoryId, int pageNo, int pageSize, String sortField, String sortDir);
    List<Book> getLatestBooks();
}
