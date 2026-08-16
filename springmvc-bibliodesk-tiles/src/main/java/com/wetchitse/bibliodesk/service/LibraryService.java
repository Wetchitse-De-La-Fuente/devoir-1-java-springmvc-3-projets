package com.wetchitse.bibliodesk.service;

import com.wetchitse.bibliodesk.entity.Book;
import com.wetchitse.bibliodesk.entity.Loan;
import com.wetchitse.bibliodesk.repository.BookRepository;
import com.wetchitse.bibliodesk.repository.LoanRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class LibraryService {

    private final BookRepository bookRepository;
    private final LoanRepository loanRepository;

    public LibraryService(BookRepository bookRepository, LoanRepository loanRepository) {
        this.bookRepository = bookRepository;
        this.loanRepository = loanRepository;
    }

    @Transactional(readOnly = true)
    public List<Book> books() {
        return bookRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Loan> loans() {
        return loanRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Book book(Long id) {
        return bookRepository.findById(id);
    }

    public void saveBook(Book book) {
        if (book.getId() == null && book.getAvailableCopies() == 0) {
            book.setAvailableCopies(book.getTotalCopies());
        }
        bookRepository.save(book);
    }

    public void deleteBook(Long id) {
        bookRepository.delete(id);
    }

    public void borrow(Long bookId, String readerName, String readerEmail, LocalDate expectedReturnDate) {
        Book book = bookRepository.findById(bookId);
        if (book == null || book.getAvailableCopies() <= 0) {
            throw new IllegalStateException("Livre indisponible");
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);

        Loan loan = new Loan(
                readerName,
                readerEmail,
                LocalDate.now(),
                expectedReturnDate,
                book
        );
        loanRepository.save(loan);
    }

    public void returnBook(Long loanId) {
        Loan loan = loanRepository.findById(loanId);
        if (loan != null && !loan.isReturned()) {
            loan.setReturned(true);

            Book book = loan.getBook();
            book.setAvailableCopies(book.getAvailableCopies() + 1);

            bookRepository.save(book);
            loanRepository.save(loan);
        }
    }

    @Transactional(readOnly = true)
    public long bookCount() {
        return bookRepository.count();
    }

    @Transactional(readOnly = true)
    public long availableCount() {
        return bookRepository.available();
    }

    @Transactional(readOnly = true)
    public long activeLoans() {
        return loanRepository.activeCount();
    }

    @Transactional(readOnly = true)
    public long loanCount() {
        return loanRepository.count();
    }
}
