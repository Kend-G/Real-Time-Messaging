package com.KendryGuerrero.Real_Time_Messaging.conversation;

import java.util.Set;
import java.util.UUID;

public record ConversationSummary(UUID id, Set<String> participants) {
}
