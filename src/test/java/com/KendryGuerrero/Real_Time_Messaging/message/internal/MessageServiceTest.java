package com.KendryGuerrero.Real_Time_Messaging.message.internal;

import com.KendryGuerrero.Real_Time_Messaging.conversation.ConversationApi;
import com.KendryGuerrero.Real_Time_Messaging.conversation.ConversationSummary;
import com.KendryGuerrero.Real_Time_Messaging.message.MessageRejectedException;
import com.KendryGuerrero.Real_Time_Messaging.message.MessageSent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.context.ApplicationEventPublisher;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

public class MessageServiceTest {
    private final ConversationApi conversations = mock(ConversationApi.class);
    private final ApplicationEventPublisher events = mock(ApplicationEventPublisher.class);
    private final MessageService service = new MessageService(conversations, events);

    private final UUID conversationId = UUID.randomUUID();

    @BeforeEach
    void givenConversationBetweenAnaAndBen() {
        when(conversations.findById(conversationId)).thenReturn(
                Optional.of(new ConversationSummary(conversationId, Set.of("ana", "ben"))));
    }

    @Test
    void publishesEventToAllParticipants() {
        var sent = service.send(conversationId, "ana", "  hello  ");

        var captor = ArgumentCaptor.forClass(MessageSent.class);
        verify(events).publishEvent(captor.capture());
        var event = captor.getValue();

        assertThat(event.messageId()).isEqualTo(sent.id());
        assertThat(event.sender()).isEqualTo("ana");
        assertThat(event.content()).isEqualTo("hello");
        assertThat(event.recipients()).containsExactlyInAnyOrder("ana", "ben");
    }
    @Test
    void rejectsMissingConversationId() {
        assertThatThrownBy(() -> service.send(null, "ana", "hi"))
                .isInstanceOf(MessageRejectedException.class);
        verifyNoInteractions(events);
    }

    @Test
    void rejectsSenderWhoIsNotAParticipant() {
        assertThatThrownBy(() -> service.send(conversationId, "carla", "hi"))
                .isInstanceOf(MessageRejectedException.class);
        verifyNoInteractions(events);
    }

    @Test
    void rejectsBlankContent() {
        assertThatThrownBy(() -> service.send(conversationId, "ana", "   "))
                .isInstanceOf(MessageRejectedException.class);
        verifyNoInteractions(events);
    }

    @Test
    void rejectsUnknownConversation() {
        assertThatThrownBy(() -> service.send(UUID.randomUUID(), "ana", "hi"))
                .isInstanceOf(MessageRejectedException.class);
        verifyNoInteractions(events);
    }

}
