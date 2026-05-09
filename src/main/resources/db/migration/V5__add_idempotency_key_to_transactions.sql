ALTER TABLE transactions
ADD COLUMN idempotency_key VARCHAR(100);

ALTER TABLE transactions
ADD CONSTRAINT uq_transactions_idempotency
UNIQUE (source_account_id, idempotency_key);