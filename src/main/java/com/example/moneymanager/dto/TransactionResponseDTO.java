package com.example.moneymanager.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class TransactionResponseDTO {

    private String id;
    private String type;
    private double amount;
    private String category;
    private String division;
    private String description;
    private LocalDateTime createdAt;
}
