package com.example.booksmanagementapp.service;

import com.example.booksmanagementapp.event.BookAvailableEvent;
import com.example.booksmanagementapp.model.Book;
import com.example.booksmanagementapp.model.Borrow;
import com.example.booksmanagementapp.repository.BookRepository;
import com.example.booksmanagementapp.repository.BorrowRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;


@Service
public class BorrowService {

    private final BorrowRepository borrowRepository;
    private final BookRepository bookRepository;
    private final ApplicationEventPublisher eventPublisher;

    public BorrowService(BorrowRepository borrowRepository, BookRepository bookRepository, ApplicationEventPublisher eventPublisher) {
        this.borrowRepository = borrowRepository;
        this.bookRepository = bookRepository;
        this.eventPublisher = eventPublisher;

    }

    public String createBorrow(Integer bookId) {

        Book book = bookRepository.findById(bookId).orElseThrow(() -> new RuntimeException("Book Not Found!"));

        if (book.getStatus() != true) {
            throw new RuntimeException("Book already borrowed!");
        }

        Borrow borrow = new Borrow();
        borrow.setBook(book);
        borrow.setBorrowDate(LocalDateTime.now());

        // update book status
        book.setStatus(false);

        borrowRepository.save(borrow); // save to db

        return "Book Successfully Borrowed! borrowId: " + borrow.getId();
    }

    public String completeBorrow(Integer borrowId) {

        Borrow borrow = borrowRepository.findById(borrowId).orElseThrow(() -> new RuntimeException("No Borrow Found!"));

        Book book = bookRepository.findById(borrow.getBook().getId()).orElseThrow(() -> new RuntimeException("Book Not Found!"));

        if (book.getStatus() != false) {
            throw new RuntimeException("Book already available!");
        }

        if (borrow.getReturnDate() != null) {
            throw new RuntimeException("This borrow record is already completed!");
        }

        borrow.setReturnDate(LocalDateTime.now());
        borrowRepository.save(borrow);


        book.setStatus(true); // make the book available again
        bookRepository.save(book);

        // publish event
        eventPublisher.publishEvent(
                new BookAvailableEvent(
                        book.getId(),
                        book.getName(),
                        book.getStatus()
                )
        );

        return "Book returned and history updated!";
    }
}
