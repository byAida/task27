package com.example.task27.enums;

public enum AllowedCurrency {
    AZN, EUR, RUB, TRY, USD;

    public static boolean isValid(String code) {
        if (code == null) return false;
        try {
            AllowedCurrency.valueOf(code.toUpperCase());
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
