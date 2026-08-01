package com.bookstore.controller;

import com.bookstore.entity.Book;
import com.bookstore.service.BookService;
import com.bookstore.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class BookController {

    @Autowired
    private BookService bookService;

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/books")
    public String viewBooksPage(Model model,
                                @RequestParam(value = "keyword", required = false) String keyword,
                                @RequestParam(value = "categoryId", required = false) Long categoryId,
                                @RequestParam(value = "pageNo", defaultValue = "1") int pageNo,
                                @RequestParam(value = "sortField", defaultValue = "title") String sortField,
                                @RequestParam(value = "sortDir", defaultValue = "asc") String sortDir) {
        
        int pageSize = 12; // Books per page
        Page<Book> page;

        if (keyword != null && !keyword.isEmpty()) {
            page = bookService.searchBooks(keyword, pageNo, pageSize, sortField, sortDir);
            model.addAttribute("keyword", keyword);
        } else if (categoryId != null) {
            page = bookService.getBooksByCategory(categoryId, pageNo, pageSize, sortField, sortDir);
            model.addAttribute("categoryId", categoryId);
        } else {
            page = bookService.findPaginated(pageNo, pageSize, sortField, sortDir);
        }

        model.addAttribute("currentPage", pageNo);
        model.addAttribute("totalPages", page.getTotalPages());
        model.addAttribute("totalItems", page.getTotalElements());
        
        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("reverseSortDir", sortDir.equals("asc") ? "desc" : "asc");
        
        model.addAttribute("books", page.getContent());
        model.addAttribute("categories", categoryService.getAllCategories());

        return "books";
    }

    @GetMapping("/books/{id}")
    public String bookDetails(@PathVariable("id") Long id, Model model) {
        Book book = bookService.getBookById(id).orElseThrow(() -> new IllegalArgumentException("Invalid book Id:" + id));
        model.addAttribute("book", book);
        return "book_details";
    }
}
