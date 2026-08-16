package com.wetchitse.bibliodesk.bootstrap;

import com.wetchitse.bibliodesk.entity.Book;
import com.wetchitse.bibliodesk.service.LibraryService;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.time.LocalDate;

@Component
public class DataInitializer {

    private final LibraryService libraryService;

    public DataInitializer(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @PostConstruct
    public void init() {
        if (libraryService.bookCount() == 0) {
            Book book1 = new Book(
                    "978-2-07-036002-4",
                    "Une si longue lettre",
                    "Mariama Bâ",
                    "Roman",
                    4,
                    4
            );
            Book book2 = new Book(
                    "978-2-7384-2156-2",
                    "L'Aventure ambiguë",
                    "Cheikh Hamidou Kane",
                    "Classique",
                    3,
                    3
            );
            Book book3 = new Book(
                    "978-2-7436-1128-9",
                    "Le Ventre de l'Atlantique",
                    "Fatou Diome",
                    "Roman",
                    5,
                    5
            );

            libraryService.saveBook(book1);
            libraryService.saveBook(book2);
            libraryService.saveBook(book3);

            libraryService.borrow(
                    book1.getId(),
                    "Aminata Ndiaye",
                    "aminata@example.com",
                    LocalDate.now().plusDays(10)
            );
            libraryService.borrow(
                    book3.getId(),
                    "Moussa Fall",
                    "moussa@example.com",
                    LocalDate.now().plusDays(14)
            );
        }
    }
}
