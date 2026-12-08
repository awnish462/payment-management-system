CREATE TABLE users (
                       id            UUID PRIMARY KEY,
                       email         VARCHAR(255) NOT NULL UNIQUE,
                       password_hash VARCHAR(100) NOT NULL,
                       created_at    TIMESTAMPTZ  NOT NULL DEFAULT now()
);

CREATE TABLE wallets (
                         id            UUID PRIMARY KEY,
                         user_id       UUID        NOT NULL REFERENCES users(id),
                         balance_minor BIGINT      NOT NULL CHECK (balance_minor >= 0),
                         currency      CHAR(3)     NOT NULL DEFAULT 'INR',
                         status        VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
                         version       BIGINT      NOT NULL DEFAULT 0,
                         updated_at    TIMESTAMPTZ NOT NULL DEFAULT now()
);
CREATE INDEX idx_wallets_user ON wallets(user_id);

CREATE TABLE ledger_entries (
                                id             BIGSERIAL PRIMARY KEY,
                                wallet_id      UUID        NOT NULL REFERENCES wallets(id),
                                transaction_id UUID        NOT NULL,
                                type           VARCHAR(10) NOT NULL,   -- DEBIT, CREDIT, REFUND
                                amount_minor   BIGINT      NOT NULL CHECK (amount_minor > 0),
                                created_at     TIMESTAMPTZ NOT NULL DEFAULT now(),
                                UNIQUE (transaction_id, wallet_id, type)
);

CREATE TABLE outbox_events (
                               id         BIGSERIAL PRIMARY KEY,
                               event_id   UUID         NOT NULL UNIQUE,
                               topic      VARCHAR(100) NOT NULL,
                               event_key  VARCHAR(100) NOT NULL,
                               payload    JSONB        NOT NULL,
                               published  BOOLEAN      NOT NULL DEFAULT FALSE,
                               created_at TIMESTAMPTZ  NOT NULL DEFAULT now()
);
CREATE INDEX idx_outbox_unpublished ON outbox_events(id) WHERE published = FALSE;

CREATE TABLE processed_events (
                                  event_id     UUID PRIMARY KEY,
                                  consumer     VARCHAR(100) NOT NULL,
                                  processed_at TIMESTAMPTZ  NOT NULL DEFAULT now()
);