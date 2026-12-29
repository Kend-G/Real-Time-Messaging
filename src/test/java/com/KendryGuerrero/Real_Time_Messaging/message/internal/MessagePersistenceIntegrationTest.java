package com.KendryGuerrero.Real_Time_Messaging.message.internal;

import com.KendryGuerrero.Real_Time_Messaging.TestContainersConfiguration;
import com.KendryGuerrero.Real_Time_Messaging.conversation.ConversationApi;
import com.KendryGuerrero.Real_Time_Messaging.message.MessageApi;
import com.KendryGuerrero.Real_Time_Messaging.message.MessageRejectedException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.Set;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@SpringBootTest
@Import(TestContainersConfiguration.class)
public class MessagePersistenceIntegrationTest {
    @Autowired
    ConversationApi conversations;

    @Autowired
    MessageApi messages;

    @MockitoBean
    SimpMessagingTemplate template;

    @Test
    void deliversAfterCommitToEveryParticipant() {
        var conversation = conversations.create("ana", Set.of("ben"));

        messages.send(conversation.id(), "ana", "hello");

        verify(template).convertAndSendToUser(eq("ana"), eq("/queue/messages"), any());
        verify(template).convertAndSendToUser(eq("ben"), eq("/queue/messages"), any());
        verifyNoMoreInteractions(template);
    }

    @Test
    void deliversNothingWhenMessageIsRejected() {
        var conversation = conversations.create("ana", Set.of("ben"));

        assertThatThrownBy(() -> messages.send(conversation.id(), "carla", "hi"))
                .isInstanceOf(MessageRejectedException.class);

        verifyNoInteractions(template);
    }
}
