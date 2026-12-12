CREATE TABLE payments (
    id       BIGINT         NOT NULL AUTO_INCREMENT,
    order_id BIGINT         NOT NULL,
    amount   DECIMAL(19, 2) NOT NULL,
    status   VARCHAR(20)    NOT NULL,
    CONSTRAINT pk_payments PRIMARY KEY (id),
    CONSTRAINT uk_payments_order_id UNIQUE (order_id),
    CONSTRAINT ck_payments_amount CHECK (amount > 0)
);
