package com.KendryGuerrero.Real_Time_Messaging.message.internal;

import com.KendryGuerrero.Real_Time_Messaging.conversation.ConversationApi;
import com.KendryGuerrero.Real_Time_Messaging.message.MessageApi;
import com.KendryGuerrero.Real_Time_Messaging.message.MessageRejectedException;
import com.KendryGuerrero.Real_Time_Messaging.message.MessageSent;
import com.KendryGuerrero.Real_Time_Messaging.message.SentMessage;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
class MessageService implements MessageApi {

    static final int MAX_CONTENT_LENGTH = 2000;
    private final ConversationApi conversations;
    private final ApplicationEventPublisher events;

    MessageService(ConversationApi conversations, ApplicationEventPublisher events) {
        this.conversations = conversations;
        this.events = events;
    }

    @Override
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

        var message = new SentMessage(UUID.randomUUID(),conversationId, sender, content.strip(), Instant.now());
        events.publishEvent(new MessageSent(message.id(), conversationId, sender, message.content(), message.sentAt(), conversation.participants()));
        return message;
    }

}
