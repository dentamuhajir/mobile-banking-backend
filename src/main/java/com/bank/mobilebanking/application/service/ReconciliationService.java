package com.bank.mobilebanking.application.service;

import com.bank.mobilebanking.domain.entity.Account;
import com.bank.mobilebanking.infrastructure.persistence.AccountRepository;
import com.bank.mobilebanking.infrastructure.persistence.LedgerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

@Service
@RequiredArgsConstructor
@Slf4j
public class ReconciliationService {

    private final AccountRepository accountRepository;
    private final LedgerRepository ledgerRepository;
    private final ExecutorService reconciliationExecutor;

    @Scheduled(fixedRate = 60000)
    public void reconcileBalances() {

        log.info("Starting reconciliation job");

        List<Account> accounts =
                accountRepository.findAll();

        if (accounts.isEmpty()) {

            log.info("No accounts found");

            return;
        }

        int batchSize = 5;

        List<List<Account>> batches =
                splitIntoBatches(accounts, batchSize);

        List<Future<?>> futures =
                new ArrayList<>();

        for (List<Account> batch : batches) {

            Future<?> future =
                    reconciliationExecutor.submit(() -> {

                        String threadName =
                                Thread.currentThread().getName();

                        log.info(
                                "Thread {} processing {} accounts",
                                threadName,
                                batch.size()
                        );

                        reconcileBatch(batch);

                        log.info(
                                "Thread {} completed batch",
                                threadName
                        );
                    });

            futures.add(future);
        }

        waitForWorkers(futures);

        log.info("Reconciliation job completed");
    }

    private void reconcileBatch(List<Account> accounts) {

        for (Account account : accounts) {

            BigDecimal ledgerBalance =
                    ledgerRepository.calculateBalance(
                            account.getId()
                    );

            BigDecimal actualBalance =
                    account.getBalance();

            if (actualBalance.compareTo(ledgerBalance) != 0) {

                log.error("""
                        BALANCE MISMATCH DETECTED
                        accountId={}
                        accountNumber={}
                        actualBalance={}
                        ledgerBalance={}
                        thread={}
                        """,
                        account.getId(),
                        account.getAccountNumber(),
                        actualBalance,
                        ledgerBalance,
                        Thread.currentThread().getName()
                );

            } else {

                log.info("""
                        RECONCILIATION SUCCESS
                        accountNumber={}
                        balance={}
                        thread={}
                        """,
                        account.getAccountNumber(),
                        actualBalance,
                        Thread.currentThread().getName()
                );
            }
        }
    }

    private void waitForWorkers(
            List<Future<?>> futures
    ) {

        for (Future<?> future : futures) {

            try {

                future.get();

            } catch (Exception e) {

                log.error(
                        "Worker execution failed",
                        e
                );
            }
        }
    }

    private List<List<Account>> splitIntoBatches(
            List<Account> accounts,
            int batchSize
    ) {

        List<List<Account>> batches =
                new ArrayList<>();

        for (
                int i = 0;
                i < accounts.size();
                i += batchSize
        ) {

            int end =
                    Math.min(i + batchSize, accounts.size());

            batches.add(
                    accounts.subList(i, end)
            );
        }

        return batches;
    }
}