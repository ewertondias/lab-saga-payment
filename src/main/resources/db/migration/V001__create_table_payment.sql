CREATE TABLE IF NOT EXISTS payment (
    id                  UUID                NOT NULL PRIMARY KEY,
    order_id            UUID                NOT NULL,
    amount              DECIMAL(10, 2)      NOT NULL,
    status              VARCHAR(50)         NOT NULL,
    created_at          TIMESTAMP           NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at          TIMESTAMP
);