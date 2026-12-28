package com.KendryGuerrero.Real_Time_Messaging.conversation.internal;

import jakarta.persistence.*;
import org.springframework.data.domain.Persistable;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "conversation")
class ConversationEntity implements Persistable<UUID> {

    @Id
    private UUID id;

    @Column(name = "created_at",nullable = false)
    private Instant createdAt;

    @ElementCollection
    @CollectionTable(name = "conversation_participant", joinColumns = @JoinColumn(name="conversation_id"))
    @Column (name = "username", nullable= false, length = 64)
    private Set<String> participants = new HashSet<>();

    @Transient
    private boolean isNew = true;

    protected ConversationEntity(){

    }

    ConversationEntity(UUID id, Set<String> participants){
        this.id = id;
        this.createdAt = Instant.now();
        this.participants = new HashSet<>(participants);
    }

    @Override
    public UUID getId() {
        return id;
    }

    @Override
    public boolean isNew() {
        return isNew;
    }
    @PostPersist
    @PostLoad
    void markNotNew(){
        this.isNew = false;
    }

    Set<String> getParticipants() {
        return participants;
    }
}
