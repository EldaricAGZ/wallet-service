package com.example.wallet_service.exception;

import java.util.UUID;

public class InsufficientFundsException extends RuntimeException {
    public InsufficientFundsException(UUID walletId) {
        super("На балансе кошелька с id: " + walletId + " не достаточно средств.");
    }
}
