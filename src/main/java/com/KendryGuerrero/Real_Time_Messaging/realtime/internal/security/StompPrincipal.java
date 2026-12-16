package com.KendryGuerrero.Real_Time_Messaging.realtime.internal.security;

import java.security.Principal;

public record StompPrincipal(String username) implements Principal {
    @Override
    public String getName() {
        return username;
    }
}
