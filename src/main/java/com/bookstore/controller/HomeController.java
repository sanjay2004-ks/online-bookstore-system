package com.bookstore.controller;

import com.bookstore.entity.Book;
import com.bookstore.service.BookService;
import com.bookstore.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private BookService bookService;
    
    @Autowired
    private CategoryService categoryService;

    @GetMapping({"/", "/home"})
    public String home(Model model) {
        List<Book> latestBooks = bookService.getLatestBooks();
        model.addAttribute("latestBooks", latestBooks);
        model.addAttribute("categories", categoryService.getAllCategories());
        return "index";
    }
}
