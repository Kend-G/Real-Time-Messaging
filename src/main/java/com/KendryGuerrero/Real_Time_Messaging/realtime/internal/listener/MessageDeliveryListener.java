package com.KendryGuerrero.Real_Time_Messaging.realtime.internal.listener;

import com.KendryGuerrero.Real_Time_Messaging.message.MessageSent;
import com.KendryGuerrero.Real_Time_Messaging.realtime.internal.payload.DeliveredMessage;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
 class MessageDeliveryListener {
    private final SimpMessagingTemplate messagingTemplate;

    public MessageDeliveryListener(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @EventListener
    void on(MessageSent event){
        var payload =  new DeliveredMessage(event.messageId()
                ,event.conversationId(),
                event.sender(),
                event.content(),
                event.sentAt().toString());


        for (String recipient : event.recipients()) {
            messagingTemplate.convertAndSendToUser(recipient,"/queue/messages", payload);
        }
          }
}
