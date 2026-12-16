package com.KendryGuerrero.Real_Time_Messaging.conversation.internal;

import com.KendryGuerrero.Real_Time_Messaging.conversation.ConversationApi;
import com.KendryGuerrero.Real_Time_Messaging.conversation.ConversationSummary;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
class InMemoryConversationService implements ConversationApi {
    private final Map<UUID, ConversationSummary> conversations = new ConcurrentHashMap<>();

    @Override
    public ConversationSummary create(String creator, Set<String> otherParticipants){
        var participants = new HashSet<>(otherParticipants);
        participants.add(creator);

        if (participants.size() <2){
            throw new IllegalArgumentException("A conversation needs at least two paarticipant");
        }
        var conversation = new ConversationSummary(UUID.randomUUID(), Set.copyOf(participants));
        conversations.put(conversation.id(), conversation);
        return conversation;
    }

    @Override
    public Optional<ConversationSummary> findById(UUID conversationId){
        return Optional.ofNullable(conversations.get(conversationId));

    }
}
