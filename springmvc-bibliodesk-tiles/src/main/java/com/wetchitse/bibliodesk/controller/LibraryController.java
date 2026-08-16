package com.wetchitse.bibliodesk.controller;

import com.wetchitse.bibliodesk.entity.Book;
import com.wetchitse.bibliodesk.service.LibraryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Controller
public class LibraryController {

    private final LibraryService libraryService;

    public LibraryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @GetMapping({"/", "/dashboard"})
    public String dashboard(Model model) {
        model.addAttribute("books", libraryService.books());
        model.addAttribute("loans", libraryService.loans());
        model.addAttribute("bookCount", libraryService.bookCount());
        model.addAttribute("availableCount", libraryService.availableCount());
        model.addAttribute("activeLoans", libraryService.activeLoans());
        model.addAttribute("loanCount", libraryService.loanCount());
        return "dashboard";
    }

    @GetMapping("/books")
    public String books(Model model) {
        model.addAttribute("books", libraryService.books());
        return "books.list";
    }

    @GetMapping("/books/new")
    public String newBook(Model model) {
        model.addAttribute("book", new Book());
        return "books.form";
    }

    @GetMapping("/books/edit/{id}")
    public String editBook(@PathVariable Long id, Model model) {
        model.addAttribute("book", libraryService.book(id));
        return "books.form";
    }

    @PostMapping("/books/save")
    public String save(@ModelAttribute Book book) {
        libraryService.saveBook(book);
        return "redirect:/books";
    }

    @PostMapping("/books/delete/{id}")
    public String delete(@PathVariable Long id) {
        libraryService.deleteBook(id);
        return "redirect:/books";
    }

    @GetMapping("/loans")
    public String loans(Model model) {
        model.addAttribute("loans", libraryService.loans());
        return "loans.list";
    }

    @GetMapping("/loans/new")
    public String newLoan(Model model) {
        model.addAttribute("books", libraryService.books());
        model.addAttribute("defaultDate", LocalDate.now().plusDays(14));
        return "loans.form";
    }

    @PostMapping("/loans/save")
    public String borrow(
            @RequestParam Long bookId,
            @RequestParam String readerName,
            @RequestParam String readerEmail,
            @RequestParam String expectedReturnDate
    ) {
        libraryService.borrow(
                bookId,
                readerName,
                readerEmail,
                LocalDate.parse(expectedReturnDate)
        );
        return "redirect:/loans";
    }

    @PostMapping("/loans/return/{id}")
    public String returned(@PathVariable Long id) {
        libraryService.returnBook(id);
        return "redirect:/loans";
    }
}
