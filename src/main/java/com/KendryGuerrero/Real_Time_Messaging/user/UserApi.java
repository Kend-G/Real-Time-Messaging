package com.KendryGuerrero.Real_Time_Messaging.user;

import java.util.Optional;
import java.util.UUID;

public interface UserApi {
    Optional<UserSummary> findById(UUID id);
    boolean exists(UUID id);

}
