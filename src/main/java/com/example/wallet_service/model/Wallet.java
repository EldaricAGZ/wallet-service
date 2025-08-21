package com.example.wallet_service.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.UUID;

@Entity
@Table(name = "wallets")
public class Wallet {

    private static final Logger LOGGER = LogManager.getLogger(Wallet.class);

    @Id
    private UUID id;

    @Column(nullable = false)
    private Long balance;

    public Wallet() {
    }

    public Wallet(Long balance, UUID id) {
        this.balance = balance;
        this.id = id;
        LOGGER.debug("Был создан кошелек с id: {}", id);
    }

    public UUID getId() {
        return id;
    }

    public Long getBalance() {
        return balance;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setBalance(Long balance) {
        this.balance = balance;
        LOGGER.debug("Баланс кошелька с id: {}, равен: {}", id, balance);
    }
}
