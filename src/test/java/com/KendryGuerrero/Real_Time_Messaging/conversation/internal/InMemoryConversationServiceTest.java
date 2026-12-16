package com.KendryGuerrero.Real_Time_Messaging.conversation.internal;

import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class InMemoryConversationServiceTest {
    private final InMemoryConversationService service = new InMemoryConversationService();

    @Test
    void includesCreatorAmongParticipants() {
        var conversation = service.create("ana", Set.of("ben"));

        assertThat(conversation.participants()).containsExactlyInAnyOrder("ana", "ben");
        assertThat(service.findById(conversation.id())).contains(conversation);
    }

    @Test
    void rejectsConversationWithOnlyOneParticipant() {
        assertThatThrownBy(() -> service.create("ana", Set.of("ana")))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
