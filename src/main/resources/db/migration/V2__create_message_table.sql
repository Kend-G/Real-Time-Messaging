CREATE TABLE message (
    id                  UUID            PRIMARY KEY,
    conversation_id     UUID            NOT NULL,
    sender              VARCHAR(64)     NOT NULL,
    content             TEXT            NOT NULL CHECK (char_length(content) <= 2000),
    sent_at             TIMESTAMP       NOT NULL
);

CREATE INDEX idx_message_conversation_sent_aat
    ON message (conversation_id, sent_at);