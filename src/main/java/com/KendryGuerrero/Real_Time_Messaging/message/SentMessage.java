package com.KendryGuerrero.Real_Time_Messaging.message;

import java.time.Instant;
import java.util.UUID;

public record SentMessage(UUID id, UUID conversationId, String sender, String content, Instant sentAt){
}
