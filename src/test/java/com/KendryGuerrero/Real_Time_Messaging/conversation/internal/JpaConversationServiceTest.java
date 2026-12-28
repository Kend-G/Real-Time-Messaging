package com.KendryGuerrero.Real_Time_Messaging.conversation.internal;

import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;

class JpaConversationServiceTest {
    private final ConversationRepository repository = mock(ConversationRepository.class);
    private final JpaConversationService service = new JpaConversationService(repository);

    @Test
    void rejectsConversationWithOnlyOneParticipant() {
        assertThatThrownBy(() -> service.create("ana", Set.of("ana")))
                .isInstanceOf(IllegalArgumentException.class);
        verifyNoInteractions(repository);
    }
}
