package com.example.moneymanager.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.moneymanager.model.Transaction;

public interface TransactionRepository 
        extends MongoRepository<Transaction, String> {

    List<Transaction> findByCreatedAtBetween(
            LocalDateTime start, LocalDateTime end);

    List<Transaction> findByCategory(String category);

    List<Transaction> findByDivision(String division);
}
