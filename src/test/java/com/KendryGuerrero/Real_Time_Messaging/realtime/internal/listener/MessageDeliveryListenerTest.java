package com.KendryGuerrero.Real_Time_Messaging.realtime.internal.listener;

import com.KendryGuerrero.Real_Time_Messaging.message.MessageSent;
import com.KendryGuerrero.Real_Time_Messaging.realtime.internal.payload.DeliveredMessage;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.messaging.simp.SimpMessagingTemplate;

import java.time.Instant;
import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

class MessageDeliveryListenerTest {

    private final SimpMessagingTemplate template = mock(SimpMessagingTemplate.class);
    private final MessageDeliveryListener listener = new MessageDeliveryListener(template);

    @Test
    void on() {
        var event = new MessageSent(
                UUID.randomUUID(),
                UUID.randomUUID(),
                "Ana", "Hello",
                Instant.now(),
                Set.of("Ana","Ben")
        );

        listener.on(event);
        verify(template).convertAndSendToUser(eq("Ana"), eq("/queue/messages"), any(DeliveredMessage.class));
        verify(template).convertAndSendToUser(eq("Ben"), eq("/queue/messages"), any(DeliveredMessage.class));
        verifyNoMoreInteractions(template);
    }

    @Test
    void deliversMessageTextAndTimestampToEachRecipient() {
        var sentAt = Instant.parse("2026-12-18T20:19:25Z");
        var event = new MessageSent(
                UUID.randomUUID(), UUID.randomUUID(), "Ana", "hello", sentAt, Set.of("Ben"));

        listener.on(event);

        var captor = ArgumentCaptor.forClass(DeliveredMessage.class);
        verify(template).convertAndSendToUser(eq("Ben"), eq("/queue/messages"), captor.capture());

        assertThat(captor.getValue().content()).isEqualTo("hello");
        assertThat(captor.getValue().sentAt()).isEqualTo("2026-12-18T20:19:25Z");
        assertThat(captor.getValue().sender()).isEqualTo("Ana");
    }
}