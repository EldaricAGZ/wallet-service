package com.example.wallet_service.exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(WalletNotFoundException.class)
    public ResponseEntity<?> handleNotFound(WalletNotFoundException walletNotFoundException) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(walletNotFoundException.getMessage());
    }

    @ExceptionHandler(InsufficientFundsException.class)
    public ResponseEntity<?> handleInsufficientFunds(InsufficientFundsException insufficientFundsException) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(insufficientFundsException.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleOtherExceptions (Exception exception) {
        return ResponseEntity.badRequest().body("Ошибка в запросе: " + exception.getMessage());
    }

}
