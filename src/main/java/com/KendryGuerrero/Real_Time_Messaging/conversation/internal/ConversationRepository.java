package com.KendryGuerrero.Real_Time_Messaging.conversation.internal;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

interface ConversationRepository extends JpaRepository<ConversationEntity, UUID> {
}
