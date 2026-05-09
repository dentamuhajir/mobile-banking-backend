-- INITIAL BALANCE TRANSACTIONS
INSERT INTO transactions (
    id,
    reference_no,
    type,
    status,
    source_account_id,
    destination_account_id,
    amount,
    description,
    created_at,
    idempotency_key
)
VALUES
(
    '11111111-1111-1111-1111-111111111111',
    'INIT-10001',
    'INITIAL_BALANCE',
    'SUCCESS',
    NULL,
    '9a1c2b3d-4e5f-6789-aaaa-bbccddeeff01',
    2000000.00,
    'Initial balance seeding',
    NOW(),
    NULL
),
(
    '22222222-2222-2222-2222-222222222222',
    'INIT-10002',
    'INITIAL_BALANCE',
    'SUCCESS',
    NULL,
    '7b2d3c4e-5f6a-7890-bbbb-ccddeeff0022',
    1500000.00,
    'Initial balance seeding',
    NOW(),
    NULL
);

-- INITIAL BALANCE LEDGER ENTRIES
INSERT INTO ledger_entries (
    id,
    transaction_id,
    account_id,
    entry_type,
    amount,
    created_at
)
VALUES
(
    gen_random_uuid(),
    '11111111-1111-1111-1111-111111111111',
    '9a1c2b3d-4e5f-6789-aaaa-bbccddeeff01',
    'CREDIT',
    2000000.00,
    NOW()
),
(
    gen_random_uuid(),
    '22222222-2222-2222-2222-222222222222',
    '7b2d3c4e-5f6a-7890-bbbb-ccddeeff0022',
    'CREDIT',
    1500000.00,
    NOW()
);