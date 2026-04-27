--liquibase formatted sql

--changeset laur:0-enable-extension
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";


--changeset laur:1-create-request
CREATE TABLE request
(
    id        UUID PRIMARY KEY,
    min_value INT NOT NULL,
    max_value INT NOT NULL
);


--changeset laur:2-create-request-status
CREATE TABLE request_status
(
    id         UUID PRIMARY KEY,
    request_id UUID        NOT NULL,
    status     VARCHAR(50) NOT NULL,
    CONSTRAINT uq_request_status UNIQUE (request_id, status),
    CONSTRAINT fk_request_status_request
        FOREIGN KEY (request_id)
            REFERENCES request (id)
            ON DELETE CASCADE
);


--changeset laur:3-create-item
CREATE TABLE item
(
    id         UUID PRIMARY KEY,
    request_id UUID NOT NULL,
    value      INT  NOT NULL,
    CONSTRAINT fk_item_request
        FOREIGN KEY (request_id)
            REFERENCES request (id)
            ON DELETE CASCADE
);


--changeset laur:4-create-analytics
CREATE TABLE analytics
(
    id         UUID PRIMARY KEY,
    request_id UUID   NOT NULL,
    result     BIGINT NOT NULL,
    CONSTRAINT fk_analytics_request
        FOREIGN KEY (request_id)
            REFERENCES request (id)
            ON DELETE CASCADE
);


--changeset laur:5-create-analytics-items
CREATE TABLE analytics_items
(
    analytics_id UUID NOT NULL,
    item_id      UUID NOT NULL,
    CONSTRAINT fk_analytics_items_analytics
        FOREIGN KEY (analytics_id)
            REFERENCES analytics (id)
            ON DELETE CASCADE
);