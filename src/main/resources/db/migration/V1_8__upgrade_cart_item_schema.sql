ALTER TABLE cart_items
    ADD COLUMN IF NOT EXISTS variant_id BIGINT,
    ADD COLUMN IF NOT EXISTS product_name_snap TEXT,
    ADD COLUMN IF NOT EXISTS unit_price_snap NUMERIC(19, 4),
    ADD COLUMN IF NOT EXISTS currency VARCHAR(3),
    ADD COLUMN IF NOT EXISTS price_adjustments JSONB,
    ADD COLUMN IF NOT EXISTS created_at TIMESTAMPZ NOT NULL DEFAULT now(),
    ADD COLUMN IF NOT EXISTS updated_at TIMESTAMPZ NOT NULL DEFAULT now();

-- Backfill snapshot
UPDATE cart_items ci
SET product_name_snap = p.name,
    unit_price_snap = p.price,
    currency = COALESCE(ci.currency, 'VND')
FROM products p
WHERE p.id = ci.product_id
    AND (ci.product_name_snap IS NULL OR ci.unit_price_snap IS NULL);

-- SET NOT NULL AFTER BACKFILL
ALTER TABLE cart_items
    ALTER COLUMN product_name_snap SET NOT NULL,
    ALTER COLUMN unit_price_snap SET NOT NULL,
    ALTER COLUMN currency SET NOT NULL;

-- UNIQUE INDEX SKU
CREATE UNIQUE INDEX IF NOT EXISTS uq_cart_item_unique_sku
    ON cart_items(cart_id, product_id, variant_id);

CREATE INDEX IF NOT EXISTS idx_cart_items_cart_id ON cart_items(id);