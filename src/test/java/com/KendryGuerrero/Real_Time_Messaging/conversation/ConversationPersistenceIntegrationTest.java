package com.KendryGuerrero.Real_Time_Messaging.conversation;


import com.KendryGuerrero.Real_Time_Messaging.TestContainersConfiguration;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import java.util.Set;

import java.util.UUID;
import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

@SpringBootTest
@Import(TestContainersConfiguration.class)
 class ConversationPersistenceIntegrationTest {

    @Autowired
    ConversationApi conversations;

    @Test
    void StoreAndLoadsParticipants(){
        var created = conversations.create("ana", Set.of("ben", "carla"));

        var loaded = conversations.findById(created.id());

        assertThat(loaded).isPresent();
        assertThat(loaded.get().participants())
                .containsExactlyInAnyOrder("ana", "ben", "carla");
    }

    @Test
    void returnsEmptyForUnknownConversation() {
        assertThat(conversations.findById(UUID.randomUUID())).isEmpty();
    }
}
