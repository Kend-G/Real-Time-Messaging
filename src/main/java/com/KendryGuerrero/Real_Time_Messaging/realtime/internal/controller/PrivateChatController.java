package com.KendryGuerrero.Real_Time_Messaging.realtime.internal.controller;

import com.KendryGuerrero.Real_Time_Messaging.realtime.internal.payload.DirectMessage;
import com.KendryGuerrero.Real_Time_Messaging.realtime.internal.payload.PrivateMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.security.Principal;

@Controller
class PrivateChatController {
    private final SimpMessagingTemplate messagingTemplate;

    PrivateChatController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/chat.private")
    public void sendPrivate(PrivateMessage message, Principal principal) {
        var outgoing = new DirectMessage(principal.getName(), message.content());

        messagingTemplate.convertAndSendToUser(message.recipient(), "/queue/private",outgoing);

        if (!principal.getName().equals(message.recipient())) {
            messagingTemplate.convertAndSendToUser(principal.getName(), "/queue/private",outgoing);
        }
    }

}
