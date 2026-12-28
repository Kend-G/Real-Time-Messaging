CREATE TABLE conversation (
    id          UUID PRIMARY KEY,
    created_at  TIMESTAMP NOT NULL DEFAULT now()
);

CREATE TABLE conversation_participant(
    conversation_id     UUID        NOT NULL REFERENCES conversation (id) ON DELETE CASCADE,
    username            VARCHAR(64) NOT NULL,
    PRIMARY KEY (conversation_id, username)
);

CREATE INDEX idx_conversation_participant_username
ON conversation_participant (username);
