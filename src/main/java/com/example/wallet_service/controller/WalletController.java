package com.example.wallet_service.controller;

import com.example.wallet_service.service.WalletService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("api/v1/wallet")
public class WalletController {

    private static final Logger LOGGER = LogManager.getLogger(WalletController.class);

    private WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
        LOGGER.debug("Создание контроллера");
    }

    @PostMapping
    public ResponseEntity<?> updateBalance(@RequestBody Map<String, Object> request) {
        UUID walletId = UUID.fromString((String) request.get("valletId"));
        String operationType = (String)request.get("operationType");
        long amount = Long.parseLong((String) request.get("amount"));

        if ("DEPOSIT".equalsIgnoreCase(operationType)) {
            walletService.deposit(walletId, amount);
        } else if ("WITHDRAW".equalsIgnoreCase(operationType)) {
            walletService.withdraw(walletId, amount);
        } else {
            LOGGER.error("Неправильный тип операции в запросе: {}", request.hashCode());
            return ResponseEntity.badRequest().body("Неправильный тип операции");
        }

        return ResponseEntity.ok(Map.of("walletId", walletId, "balance", walletService.getBalance(walletId)));
    }

    @GetMapping("api/v1/wallets/{walletId}")
    public ResponseEntity<?> getBalance(@PathVariable UUID walletId) {
        Long balance = walletService.getBalance(walletId);
        return ResponseEntity.ok(Map.of("walletId", walletId, "balance", balance));
    }
}
