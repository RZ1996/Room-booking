CREATE TABLE idempotency_key (
    id              BIGINT       NOT NULL AUTO_INCREMENT,
    idempotency_key VARCHAR(100) NOT NULL,
    user_id         BIGINT       NOT NULL,
    booking_id      BIGINT       NOT NULL,
    created_at      DATETIME(6)  NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_idempotency_key_user UNIQUE (idempotency_key, user_id),
    CONSTRAINT fk_idempotency_key_user FOREIGN KEY (user_id) REFERENCES user (id),
    CONSTRAINT fk_idempotency_key_booking FOREIGN KEY (booking_id) REFERENCES booking (id)
) ENGINE = InnoDB;

CREATE INDEX idx_idempotency_key_created_at ON idempotency_key (created_at);
