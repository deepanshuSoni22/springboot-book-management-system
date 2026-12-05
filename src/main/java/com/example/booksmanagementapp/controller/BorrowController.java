package com.example.booksmanagementapp.controller;

import com.example.booksmanagementapp.service.BorrowService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/borrow")
public class BorrowController {

    private final BorrowService borrowService;

    public BorrowController(BorrowService borrowService) {
        this.borrowService = borrowService;
    }

    @GetMapping("/{bookId}")
    public String borrowBook(@PathVariable Integer bookId) {
        return borrowService.createBorrow(bookId);
    }

    @PutMapping("/complete/{borrowId}")
    public String completeBorrow(@PathVariable Integer borrowId) {
        return borrowService.completeBorrow(borrowId);
    }

}
