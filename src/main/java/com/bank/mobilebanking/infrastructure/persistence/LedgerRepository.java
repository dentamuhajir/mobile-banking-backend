package com.bank.mobilebanking.infrastructure.persistence;

import com.bank.mobilebanking.domain.entity.LedgerEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.UUID;

public interface LedgerRepository extends JpaRepository<LedgerEntry, UUID> {
    @Query("""
        SELECT
            COALESCE(
                SUM(
                    CASE
                        WHEN l.entryType = 'CREDIT'
                            THEN l.amount

                        WHEN l.entryType = 'DEBIT'
                            THEN -l.amount

                        ELSE 0
                    END
                ),
                0
            )
        FROM LedgerEntry l
        WHERE l.accountId = :accountId
        """)
    BigDecimal calculateBalance(UUID accountId);
}