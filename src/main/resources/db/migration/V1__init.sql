CREATE TABLE reports
(
    id          UUID        NOT NULL,
    status      VARCHAR(50) NOT NULL,
    type        VARCHAR(50) NOT NULL,
    car_details VARCHAR(50) NOT NULL,
    user_id     UUID        NOT NULL,
    created_at  TIMESTAMP WITHOUT TIME ZONE,
    updated_at  TIMESTAMP WITHOUT TIME ZONE,
    CONSTRAINT pk_reports PRIMARY KEY (id)
);

CREATE TABLE users
(
    id          UUID        NOT NULL,
    name        VARCHAR(50) NOT NULL,
    password    VARCHAR(50) NOT NULL,
    role        VARCHAR(20) NOT NULL,
    phonenumber VARCHAR(15) NOT NULL,
    CONSTRAINT pk_users PRIMARY KEY (id)
);

ALTER TABLE reports
    ADD CONSTRAINT FK_REPORTS_ON_USER FOREIGN KEY (user_id) REFERENCES users (id);