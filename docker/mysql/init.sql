CREATE TABLE IF NOT EXISTS t_order (
    id          VARCHAR(64)  PRIMARY KEY,
    product_id  VARCHAR(64)  NOT NULL,
    count       INT          NOT NULL,
    status      VARCHAR(32)  NOT NULL,
    created_at  DATETIME     DEFAULT CURRENT_TIMESTAMP
);

-- 初始化商品库存（后面接 Redis 时可写入 Redis，这里先留订单表）