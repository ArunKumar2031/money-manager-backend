package com.example.moneymanager.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.moneymanager.dto.TransactionRequestDTO;
import com.example.moneymanager.model.Transaction;
import com.example.moneymanager.service.TransactionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService service;

    @PostMapping
    public ResponseEntity<Transaction> add(@RequestBody TransactionRequestDTO dto) {
        return ResponseEntity.ok(service.addTransaction(dto));
    }

    @GetMapping
    public ResponseEntity<List<Transaction>> getAll() {
        return ResponseEntity.ok(service.getAllTransactions());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Transaction> update(
            @PathVariable String id,
            @RequestBody TransactionRequestDTO dto) {
        return ResponseEntity.ok(service.updateTransaction(id, dto));
    }

    @GetMapping("/filter")
    public ResponseEntity<List<Transaction>> filter(
            @RequestParam LocalDate start,
            @RequestParam LocalDate end) {
        return ResponseEntity.ok(service.filterByDate(start, end));
    }

    @GetMapping("/summary")
    public ResponseEntity<Map<String, Double>> summary(
            @RequestParam String type) {
        return ResponseEntity.ok(service.getSummary(type));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.deleteTransaction(id);
        return ResponseEntity.noContent().build();
    }

}
