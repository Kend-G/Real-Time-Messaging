package com.KendryGuerrero.Real_Time_Messaging.realtime.internal.payload;

import java.util.UUID;

public record DeliveredMessage(UUID messageId, UUID conversationId, String sender, String content, String sentAt) {
}
