-- Main user account table
CREATE TABLE user_account
(
    id                      UUID PRIMARY KEY,

    email                   VARCHAR(255)             NOT NULL UNIQUE,
    password                VARCHAR(255)             NOT NULL,

    enabled                 BOOLEAN                  NOT NULL DEFAULT TRUE,
    account_non_expired     BOOLEAN                  NOT NULL DEFAULT TRUE,
    account_non_locked      BOOLEAN                  NOT NULL DEFAULT TRUE,
    credentials_non_expired BOOLEAN                  NOT NULL DEFAULT TRUE,

    created_at              TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at              TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- User roles collection table
CREATE TABLE user_roles
(
    user_id UUID         NOT NULL,
    role    VARCHAR(255) NOT NULL,

    CONSTRAINT fk_user_roles_user
        FOREIGN KEY (user_id)
            REFERENCES user_account (id)
            ON DELETE CASCADE,

    CONSTRAINT pk_user_roles
        PRIMARY KEY (user_id, role)
);

-- Index for looking up users by email
CREATE INDEX idx_user_account_email
    ON user_account (email);
