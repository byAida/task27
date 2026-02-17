package com.example.task27.controller;

import com.example.task27.dto.CurrencyRequest;
import com.example.task27.enums.AllowedCurrency;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/currency")
public class CurrencyController {

    @PostMapping("/convert")
    public ResponseEntity<?> convert(@RequestBody CurrencyRequest request) {

        if (!AllowedCurrency.isValid(request.getFrom()) || !AllowedCurrency.isValid(request.getTo())) {
            return ResponseEntity.badRequest().body("Xəta: Yalnız AZN, EUR, RUB, TRY, USD istifadə edilə bilər.");
        }

        return ResponseEntity.ok(Map.of(
                "status", "Uğurlu",
                "message", request.getAmount() + " " + request.getFrom() + " məbləği qəbul edildi."
        ));
    }
}
