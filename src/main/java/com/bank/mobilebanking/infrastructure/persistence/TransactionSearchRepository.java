package com.bank.mobilebanking.infrastructure.persistence;

import com.bank.mobilebanking.infrastructure.search.document.TransactionDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface TransactionSearchRepository
        extends ElasticsearchRepository<TransactionDocument, String> {
}