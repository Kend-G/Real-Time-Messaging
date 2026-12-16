package com.KendryGuerrero.Real_Time_Messaging.user.internal;

import com.KendryGuerrero.Real_Time_Messaging.user.UserApi;
import com.KendryGuerrero.Real_Time_Messaging.user.UserSummary;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
@Service
public class InMemoryUserDirectory implements UserApi {
    private final Map<UUID, UserSummary> users = new ConcurrentHashMap<>();
    @Override
    public Optional<UserSummary> findById(UUID id) {
        return Optional.ofNullable(users.get(id));
    }

    @Override
    public boolean exists(UUID id) {
        return users.containsKey(id);
    }
}
