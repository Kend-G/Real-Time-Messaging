package com.KendryGuerrero.Real_Time_Messaging.realtime.internal.listener;

import com.KendryGuerrero.Real_Time_Messaging.message.MessageSent;
import com.KendryGuerrero.Real_Time_Messaging.realtime.internal.payload.DeliveredMessage;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
 class MessageDeliveryListener {
    private final SimpMessagingTemplate messagingTemplate;

    public MessageDeliveryListener(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    // to prevent a delivery before commit and failure coupling, we only deliver after commits successfully
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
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
