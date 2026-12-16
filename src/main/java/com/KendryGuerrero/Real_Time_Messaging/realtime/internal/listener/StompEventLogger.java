package com.KendryGuerrero.Real_Time_Messaging.realtime.internal.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionConnectedEvent;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;
import org.springframework.web.socket.messaging.SessionSubscribeEvent;

@Component
class StompEventLogger {
    private static final Logger log = LoggerFactory.getLogger(StompEventLogger.class);

    @EventListener
    void onConnected(SessionConnectedEvent event){
        var headers = StompHeaderAccessor.wrap(event.getMessage());
        var user = event.getUser();
        log.info("STOMP connected: user={}, sessionID={}", user!=null ? user.getName(): null, headers.getSessionId());

    }

    @EventListener
    void onSubscribe(SessionSubscribeEvent event){
        var headers = StompHeaderAccessor.wrap(event.getMessage());
        log.info("Stomp subscribe: sessionID={}, destination={}", headers.getSessionId(), headers.getDestination());

    }

    @EventListener
    void onDisconnect(SessionDisconnectEvent event){
        log.info("STOMP disconnected: sessionId={}, status={}", event.getSessionId(), event.getCloseStatus());
    }
}
