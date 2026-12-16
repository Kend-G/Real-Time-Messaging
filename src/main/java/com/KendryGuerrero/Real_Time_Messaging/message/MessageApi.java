package com.KendryGuerrero.Real_Time_Messaging.message;

import java.util.UUID;

public interface MessageApi {
    SentMessage send(UUID conversationId, String sender, String content);
}
