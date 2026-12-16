package com.KendryGuerrero.Real_Time_Messaging.realtime.internal.security;


import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.messaging.support.MessageHeaderAccessor;
import org.springframework.stereotype.Component;

/** this is for dev only*/
@Component
public class DevLoginInterceptor implements ChannelInterceptor {

    @Override
    public Message<?> preSend(Message<?> message, MessageChannel channel){
        StompHeaderAccessor accessor = MessageHeaderAccessor.getAccessor(message,StompHeaderAccessor.class);

        if(accessor != null && StompCommand.CONNECT.equals(accessor.getCommand())){
            String login= accessor.getLogin();

            if(login== null || login.isBlank()){
                throw new IllegalArgumentException("A login header is needed");
            }
            accessor.setUser(new StompPrincipal(login.trim()));

        }
        return message;
    }



}
