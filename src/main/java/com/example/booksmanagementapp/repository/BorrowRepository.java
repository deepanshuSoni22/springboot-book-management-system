package com.example.booksmanagementapp.repository;

import com.example.booksmanagementapp.model.Borrow;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BorrowRepository extends JpaRepository<Borrow, Integer> {
}
