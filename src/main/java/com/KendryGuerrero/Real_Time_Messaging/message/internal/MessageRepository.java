package com.KendryGuerrero.Real_Time_Messaging.message.internal;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

interface MessageRepository extends JpaRepository<MessageEntity, UUID> {
}
