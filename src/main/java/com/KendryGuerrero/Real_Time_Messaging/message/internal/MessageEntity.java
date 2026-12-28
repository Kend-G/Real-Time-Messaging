package com.KendryGuerrero.Real_Time_Messaging.message.internal;

import jakarta.persistence.*;
import org.springframework.data.domain.Persistable;

import java.time.Instant;
import java.util.UUID;


@Entity
@Table(name = "message")
class MessageEntity implements Persistable<UUID> {

    @Id
    private UUID id;

    @Column(name = "conversation_id", nullable = false)
    private UUID conversationId;

    @Column(name = "sender", nullable = false, length = 64)
    private String sender;

    @Column(name= "content", nullable = false)
    private String content;

    @Column(name = "sent_at", nullable = false)
    private Instant sentAt;

    @Transient
    private boolean isNew = true;

    protected MessageEntity() {

    }

    MessageEntity(UUID id, UUID conversationId, String sender, String content, Instant sentAt) {
        this.id = id;
        this.conversationId = conversationId;
        this.sender = sender;
        this.content = content;
        this.sentAt = sentAt;
    }

    @Override
    public UUID getId(){
        return id;
    }

    @Override
    public boolean isNew() {
        return isNew;
    }

    @PostPersist
    @PostLoad
    void markNotNew() {
        this.isNew = false;
    }

    UUID getConversationId(){return conversationId;}
    String getSender(){return sender;}
    String getContent(){return content;}
    Instant getSentAt(){return sentAt;}


}
