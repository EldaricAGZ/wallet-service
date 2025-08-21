package com.example.wallet_service.service;

import com.example.wallet_service.exception.InsufficientFundsException;
import com.example.wallet_service.exception.WalletNotFoundException;
import com.example.wallet_service.model.Wallet;
import com.example.wallet_service.repository.WalletRepository;
import jakarta.transaction.Transactional;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class WalletService {

    private static final Logger LOGGER = LogManager.getLogger(WalletService.class);

    private final WalletRepository walletRepository;

    public WalletService(WalletRepository walletRepository) {
        LOGGER.debug("Создание объекта сервиса для работы с валлетами");
        this.walletRepository = walletRepository;
    }

    public Long getBalance(UUID id) {
        return walletRepository.findById(id)
                .orElseThrow(() -> new WalletNotFoundException(id))
                .getBalance();
    }

    @Transactional
    public void deposit(UUID id, long amount) {
        Wallet wallet = walletRepository.findById(id)
                        .orElseThrow(() -> new WalletNotFoundException(id)
                        );

        wallet.setBalance(wallet.getBalance() + amount);
        walletRepository.save(wallet);

        LOGGER.debug("Транзакция по пополнению баланса на {} \n Id of wallet: {}", amount, id);
    }

    @Transactional
    public void withdraw(UUID id, long amount) {
        Wallet wallet = walletRepository.findById(id)
                .orElseThrow(() -> new WalletNotFoundException(id)
                );

        if (wallet.getBalance() < amount) throw new InsufficientFundsException(id);

        wallet.setBalance(wallet.getBalance() - amount);
        walletRepository.save(wallet);

        LOGGER.debug("Транзакция по списанию с баланса на {} \n Id of wallet: {}", amount, id);
    }
}
