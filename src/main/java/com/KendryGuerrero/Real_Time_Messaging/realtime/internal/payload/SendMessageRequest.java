package com.KendryGuerrero.Real_Time_Messaging.realtime.internal.payload;

import java.util.UUID;

public record SendMessageRequest(UUID conversationId, String content) {
}
