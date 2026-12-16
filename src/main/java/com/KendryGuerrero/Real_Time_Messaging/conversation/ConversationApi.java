package com.KendryGuerrero.Real_Time_Messaging.conversation;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public interface ConversationApi {


    ConversationSummary create(String creator, Set<String> otherParticipants);

    Optional<ConversationSummary> findById(UUID conversationId);

}
