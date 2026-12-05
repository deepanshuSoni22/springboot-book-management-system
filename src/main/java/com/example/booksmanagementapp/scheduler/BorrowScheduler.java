package com.example.booksmanagementapp.scheduler;

import com.example.booksmanagementapp.model.Borrow;
import com.example.booksmanagementapp.repository.BorrowRepository;
import com.example.booksmanagementapp.service.BorrowService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
public class BorrowScheduler {

    private final BorrowService borrowService;
    private final BorrowRepository borrowRepository;

    public BorrowScheduler(BorrowService borrowService, BorrowRepository borrowRepository) {
        this.borrowService = borrowService;
        this.borrowRepository = borrowRepository;
    }

    @Scheduled(cron = "0 * * * * *")
    @Transactional
    public void autoCompleteBorrow() {
        System.out.println("Running auto-complete check...");

        // Logic: Find all borrows that haven't been returned yet
        List<Borrow> activeBorrows = borrowRepository.findAll()
                .stream()
                .filter(borrow -> borrow.getReturnDate() == null)
                .toList();

        for (Borrow borrow : activeBorrows) {
            // Add your specific condition here (e.g., if borrowed > 5 mins ago)
            borrowService.completeBorrow(borrow.getId());
        }

    }
}