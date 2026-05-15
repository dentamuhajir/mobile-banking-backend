package com.bank.mobilebanking.web.controller;

import com.bank.mobilebanking.application.service.TransactionSearchService;
import com.bank.mobilebanking.infrastructure.search.document.TransactionDocument;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionSearchController {
    private final TransactionSearchService transactionSearchService;
    @GetMapping("/search")
    public List<TransactionDocument> search(
            @RequestParam String q
    ) {
        return transactionSearchService.search(q);
    }
}
