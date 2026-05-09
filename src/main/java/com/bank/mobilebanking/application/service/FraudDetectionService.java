package com.bank.mobilebanking.application.service;

import com.bank.mobilebanking.domain.entity.Transaction;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@Slf4j
public class FraudDetectionService {

    @Async
    public void analyzeTransaction(Transaction tx) {

        log.info("Fraud detection started for tx={}", tx.getReferenceNo());

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        if (tx.getAmount().compareTo(new BigDecimal("5000")) > 0) {

            log.warn("""
                    SUSPICIOUS TRANSACTION DETECTED
                    ref={}
                    amount={}
                    sourceAccount={}
                    destinationAccount={}
                    """,
                    tx.getReferenceNo(),
                    tx.getAmount(),
                    tx.getSourceAccountId(),
                    tx.getDestinationAccountId()
            );
        }

        log.info("Fraud detection completed for tx={}", tx.getReferenceNo());
    }
}