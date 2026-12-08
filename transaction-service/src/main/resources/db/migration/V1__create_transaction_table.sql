CREATE TABLE transactions (
                              id UUID PRIMARY KEY,
                              user_id UUID NOT NULL,
                              idempotency_key VARCHAR(100) NOT NULL,
                              from_wallet_id UUID NOT NULL,
                              to_wallet_id UUID NOT NULL,
                              amount_minor BIGINT NOT NULL CHECK (amount_minor > 0),
                              currency CHAR(3) NOT NULL,
                              status VARCHAR(20) NOT NULL,                    -- PENDING, COMPLETED, FAILED
                              failure_reason VARCHAR(100),
                              created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
                              updated_at TIMESTAMPTZ NOT NULL DEFAULT now(),
                              version BIGINT NOT NULL DEFAULT 0,
                              UNIQUE (user_id, idempotency_key)
);
-- plus outbox_events and processed_events (same definitions as above)