package com.KendryGuerrero.Real_Time_Messaging.conversation.internal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.Set;

public record CreateConversationRequest(@NotBlank String creator, @NotEmpty Set<String> participants) {
}
