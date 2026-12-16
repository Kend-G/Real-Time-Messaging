package com.KendryGuerrero.Real_Time_Messaging.realtime.internal.controller;

import com.KendryGuerrero.Real_Time_Messaging.realtime.internal.payload.ChatMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

import java.security.Principal;

@Controller
public class PublicChatController {
    @MessageMapping("/chat.send")
    @SendTo("/topic/public")
    public ChatMessage send(ChatMessage message, Principal principal) {
        return new ChatMessage(principal.getName(), message.content());
    }
}
