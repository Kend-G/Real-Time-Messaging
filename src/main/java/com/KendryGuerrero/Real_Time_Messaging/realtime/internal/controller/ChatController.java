package com.KendryGuerrero.Real_Time_Messaging.realtime.internal.controller;

import com.KendryGuerrero.Real_Time_Messaging.message.MessageApi;
import com.KendryGuerrero.Real_Time_Messaging.message.MessageRejectedException;
import com.KendryGuerrero.Real_Time_Messaging.realtime.internal.payload.ErrorPayload;
import com.KendryGuerrero.Real_Time_Messaging.realtime.internal.payload.SendMessageRequest;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.messaging.handler.annotation.MessageExceptionHandler;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.annotation.SendToUser;
import org.springframework.stereotype.Controller;

import java.security.Principal;


@Controller
class ChatController {
private final MessageApi messages;
private static final Logger log = LoggerFactory.getLogger(ChatController.class);



ChatController(MessageApi messages) {
this.messages = messages;
}

@MessageMapping("/chat.send")
    public void send(SendMessageRequest request, Principal principal) {
    messages.send(request.conversationId(), principal.getName(), request.content());
}
@MessageExceptionHandler(MessageRejectedException.class)
@SendToUser(destinations = "/queue/errors", broadcast = false)

public ErrorPayload handleRejected(MessageRejectedException ex){
    return new ErrorPayload(ex.getMessage());
}

@MessageExceptionHandler
    @SendToUser(destinations = "/queue/errors", broadcast = false)
    public ErrorPayload handleException(MessageRejectedException ex){
    log.error("Unexpected error while Handling STOMP message");
    return new ErrorPayload("the message could no be processed");
    }
}
