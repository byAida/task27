package com.example.task27.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class CurrencyRequest {
    private LocalDate date;
    private String from;
    private String to;
    private BigDecimal amount;
}