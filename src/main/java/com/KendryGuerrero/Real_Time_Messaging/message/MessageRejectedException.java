package com.KendryGuerrero.Real_Time_Messaging.message;

public class MessageRejectedException extends RuntimeException {
    public MessageRejectedException(String reason) {
        super(reason);
    }
}
