package com.KendryGuerrero.Real_Time_Messaging.message;

import java.time.Instant;
import java.util.Set;
import java.util.UUID;

public record MessageSent(UUID messageId, UUID conversationId, String sender, String content, Instant sentAt, Set<String> recipients) {
}
