package com.example.moneymanager.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import com.example.moneymanager.dto.TransactionRequestDTO;
import com.example.moneymanager.model.Transaction;

public interface TransactionService {

    Transaction addTransaction(TransactionRequestDTO dto);

    Transaction updateTransaction(String id, TransactionRequestDTO dto);

    List<Transaction> getAllTransactions();

    List<Transaction> filterByDate(LocalDate start, LocalDate end);

    Map<String, Double> getSummary(String type);
    
    void deleteTransaction(String id);

}
