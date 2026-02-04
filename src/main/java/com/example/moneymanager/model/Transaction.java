package com.example.moneymanager.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(collection = "transactions")
public class Transaction {

    @Id
    private String id;

    private String type;        // INCOME or EXPENSE
    private double amount;

    private String category;    // FOOD, FUEL, MEDICAL, etc.
    private String division;    // PERSONAL or OFFICE

    private String description;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
