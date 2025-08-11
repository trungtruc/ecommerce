ALTER TABLE carts
    ADD COLUMN IF NOT EXISTS owner_type VARCHAR(16),
    ADD COLUMN IF NOT EXISTS owner_id BIGINT,
    ADD COLUMN IF NOT EXISTS guest_token VARCHAR(64),
    ADD COLUMN IF NOT EXISTS currency VARCHAR(3),
    ADD COLUMN IF NOT EXISTS region VARCHAR(8),
    ADD COLUMN IF NOT EXISTS version BIGINT NOT NULL DEFAULT 0,
    ADD COLUMN IF NOT EXISTS applied_promos JSONB,
    ADD COLUMN IF NOT EXISTS expires_at TIMESTAMPZ;

-- Backfill default value
UPDATE carts SET currency = 'VND' WHERE currency IS NULL;
UPDATE carts SET owner_type = COALESCE(owner_type, 'USER');

-- SET NOT NULL
ALTER TABLE carts
    ALTER COLUMN owner_type SET NOT NULL,
    ALTER COLUMN currency SET NOT NULL;

-- Index/Unique Index
CREATE UNIQUE INDEX IF NOT EXISTS uq_carts_owner_user
    ON carts(owner_type, owner_id) WHERE owner_type = 'USER';

CREATE UNIQUE INDEX IF NOT EXISTS uq_carts_owner_guest
    ON carts(owner_type, guest_token) WHERE owner_type = 'GUEST';

CREATE UNIQUE INDEX IF NOT EXISTS idx_carts_expires_at ON carts(expires_at);