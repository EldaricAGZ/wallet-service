package com.example.wallet_service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class WalletServiceApplication {

	private static final Logger LOGGER = LogManager.getLogger(WalletServiceApplication.class);

	public static void main(String[] args) {
		LOGGER.debug("Начало работы основного потока");
		SpringApplication.run(WalletServiceApplication.class, args);
		LOGGER.debug("Окончание работы основного потока");
	}

}
