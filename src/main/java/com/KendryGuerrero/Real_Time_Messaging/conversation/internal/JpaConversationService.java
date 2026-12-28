package com.KendryGuerrero.Real_Time_Messaging.conversation.internal;

import com.KendryGuerrero.Real_Time_Messaging.conversation.ConversationApi;
import com.KendryGuerrero.Real_Time_Messaging.conversation.ConversationSummary;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Service
@Transactional
class JpaConversationService implements ConversationApi {
    private final ConversationRepository repository;

    JpaConversationService(final ConversationRepository repository) {
        this.repository = repository;
    }

    @Override
    public ConversationSummary create(String creator, Set<String> otherParticipants){
        var participants = new HashSet<>(otherParticipants);

        participants.add(creator);

        if(participants.size()<2){
            throw new IllegalArgumentException("A conversation needs at least two participants");
        }
        var saved = repository.save(new ConversationEntity(UUID.randomUUID(), participants));
        return toSummary(saved);
    }
    @Override
    @Transactional
    public Optional<ConversationSummary> findById(UUID conversationId){
        return repository.findById(conversationId).map(JpaConversationService::toSummary);
    }

    private static ConversationSummary toSummary(ConversationEntity entity){

        return new ConversationSummary(entity.getId(), Set.copyOf(entity.getParticipants()));
    }

}
