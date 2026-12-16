package com.KendryGuerrero.Real_Time_Messaging.user;
import java.util.UUID;

public record UserSummary(UUID id, String username, String displayName) {
}
