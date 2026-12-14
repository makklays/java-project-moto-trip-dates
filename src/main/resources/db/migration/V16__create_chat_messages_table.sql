-- V16__create_chat_messages_table.sql
-- Migration #16: create table chat_messages

-- Таблица сообщений чата (определенного чата)
CREATE TABLE IF NOT EXISTS chat_messages
(
    id           BIGSERIAL PRIMARY KEY,
    chat_id      BIGINT NOT NULL REFERENCES chats(id) ON DELETE CASCADE,
    sender_id    BIGINT REFERENCES users(id) ON DELETE SET NULL, -- SET NULL, чтобы удаление юзера не ломало историю

    message_text TEXT NOT NULL,
    is_read      BOOLEAN NOT NULL DEFAULT FALSE,

    created_at   TIMESTAMP WITH TIME ZONE DEFAULT now()
);

CREATE INDEX idx_messages_chat_id ON chat_messages(chat_id);

