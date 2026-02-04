package com.example.moneymanager.dto;

import lombok.Data;

@Data
public class TransactionRequestDTO {

    private String type;
    private double amount;
    private String category;
    private String division;
    private String description;
}
