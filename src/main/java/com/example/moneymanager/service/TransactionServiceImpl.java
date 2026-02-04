package com.example.moneymanager.service;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.moneymanager.dto.TransactionRequestDTO;
import com.example.moneymanager.exception.EditTimeExpiredException;
import com.example.moneymanager.model.Transaction;
import com.example.moneymanager.repository.TransactionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository repository;

    @Override
    public Transaction addTransaction(TransactionRequestDTO dto) {
        Transaction tx = new Transaction();
        tx.setType(dto.getType());
        tx.setAmount(dto.getAmount());
        tx.setCategory(dto.getCategory());
        tx.setDivision(dto.getDivision());
        tx.setDescription(dto.getDescription());
        tx.setCreatedAt(LocalDateTime.now());
        tx.setUpdatedAt(LocalDateTime.now());

        return repository.save(tx);
    }

    @Override
    public Transaction updateTransaction(String id, TransactionRequestDTO dto) {
        Transaction tx = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        long hours = Duration.between(tx.getCreatedAt(), LocalDateTime.now()).toHours();

        if (hours > 12) {
            throw new EditTimeExpiredException("Editing allowed only within 12 hours");
        }

        tx.setAmount(dto.getAmount());
        tx.setCategory(dto.getCategory());
        tx.setDivision(dto.getDivision());
        tx.setDescription(dto.getDescription());
        tx.setUpdatedAt(LocalDateTime.now());

        return repository.save(tx);
    }

    @Override
    public List<Transaction> getAllTransactions() {
        return repository.findAll();
    }

    @Override
    public List<Transaction> filterByDate(LocalDate start, LocalDate end) {
        return repository.findByCreatedAtBetween(
                start.atStartOfDay(),
                end.plusDays(1).atStartOfDay()
        );
    }

    @Override
    public Map<String, Double> getSummary(String type) {
        List<Transaction> list = repository.findAll();
        Map<String, Double> summary = new HashMap<>();

        for (Transaction tx : list) {
            if (tx.getType().equalsIgnoreCase(type)) {
                summary.put(
                        tx.getCategory(),
                        summary.getOrDefault(tx.getCategory(), 0.0) + tx.getAmount()
                );
            }
        }
        return summary;
    }
    @Override
    public void deleteTransaction(String id) {
        repository.deleteById(id);
    }

}
