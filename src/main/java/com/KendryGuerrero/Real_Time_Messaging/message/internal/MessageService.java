package com.KendryGuerrero.Real_Time_Messaging.message.internal;

import com.KendryGuerrero.Real_Time_Messaging.conversation.ConversationApi;
import com.KendryGuerrero.Real_Time_Messaging.message.MessageApi;
import com.KendryGuerrero.Real_Time_Messaging.message.MessageRejectedException;
import com.KendryGuerrero.Real_Time_Messaging.message.MessageSent;
import com.KendryGuerrero.Real_Time_Messaging.message.SentMessage;
import jakarta.transaction.Transactional;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Service
class MessageService implements MessageApi {

    static final int MAX_CONTENT_LENGTH = 2000;

    private final ConversationApi conversations;
    private final ApplicationEventPublisher events;
    public MessageRepository repository;

    MessageService(ConversationApi conversations, MessageRepository repository, ApplicationEventPublisher events) {
        this.conversations = conversations;
        this.repository = repository;
        this.events = events;
    }

    @Override
    @Transactional
    public SentMessage send(UUID conversationId, String sender, String content){
        if (conversationId == null){
            throw new MessageRejectedException("A conversation is required");
        }
        if(content == null || content.isBlank()){
            throw new MessageRejectedException("Message content is empty");

        }
        if(content.length() > MAX_CONTENT_LENGTH){
            throw new MessageRejectedException("Message is too long");

        }

        var conversation= conversations.findById(conversationId).orElseThrow(()-> new MessageRejectedException("Unknown conversation"));
        if(!conversation.participants().contains(sender)){
            throw new MessageRejectedException("Sender is not a participant of this conversation");
        }

        var entity = new MessageEntity(UUID.randomUUID(), conversationId, sender,
                content.strip(),Instant.now().truncatedTo(ChronoUnit.MICROS));
        repository.save(entity);

        var message = new SentMessage(entity.getId(), conversationId, sender, entity.getContent(), entity.getSentAt());

        events.publishEvent(new MessageSent(message.id(), conversationId, sender, message.content(), message.sentAt(), conversation.participants()));
        return message;


    }

}
