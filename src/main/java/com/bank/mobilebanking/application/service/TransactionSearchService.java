package com.bank.mobilebanking.application.service;

import co.elastic.clients.elasticsearch._types.query_dsl.Operator;
import com.bank.mobilebanking.infrastructure.search.document.TransactionDocument;
import lombok.RequiredArgsConstructor;
import org.springframework.data.elasticsearch.client.elc.NativeQuery;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.stereotype.Service;

import java.util.List;

import static co.elastic.clients.elasticsearch._types.query_dsl.QueryBuilders.match;

@Service
@RequiredArgsConstructor
public class TransactionSearchService {

    private final ElasticsearchOperations elasticsearchOperations;

    public List<TransactionDocument> search(String keyword) {

        System.out.println("Searching for transactions with keyword: " + keyword);
        NativeQuery query = NativeQuery.builder()
                .withQuery(
                        match(m -> m
                                .field("description")
                                .query(keyword)
                                .operator(Operator.Or)
                                .fuzziness("AUTO")
                        )
                )
                .build();

        System.out.println("Generated query: " + query);


        return elasticsearchOperations.search(
                        query,
                        TransactionDocument.class
                )
                .stream()
                .map(SearchHit::getContent)
                .toList();
    }
}