package com.bank.mobilebanking.application.service;

import com.bank.mobilebanking.domain.entity.Transaction;
import com.bank.mobilebanking.domain.entity.User;
import com.bank.mobilebanking.infrastructure.persistence.TransactionSearchRepository;
import com.bank.mobilebanking.infrastructure.search.document.TransactionDocument;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;

@Service
@RequiredArgsConstructor
public class TransactionIndexService {
    private final TransactionSearchRepository transactionSearchRepository;

    public void index(Transaction transaction) {

        TransactionDocument document =
                TransactionDocument.builder()
                        .id(transaction.getId().toString())
                        .description(transaction.getDescription())
                        .sourceAccountNumber(
                                transaction.getSourceAccountId().toString()
                        )
                        .destinationAccountNumber(
                                transaction.getDestinationAccountId().toString()
                        )
                        .amount(transaction.getAmount())
//                        .createdAt(transaction.getCreatedAt())
                        .createdAt(
                                transaction.getCreatedAt()
                                        .format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
                        )
                        .build();

        transactionSearchRepository.save(document);
    }

}
