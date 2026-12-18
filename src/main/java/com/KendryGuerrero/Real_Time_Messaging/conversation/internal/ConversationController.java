package com.KendryGuerrero.Real_Time_Messaging.conversation.internal;

import com.KendryGuerrero.Real_Time_Messaging.conversation.ConversationApi;
import com.KendryGuerrero.Real_Time_Messaging.conversation.ConversationSummary;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/conversations")
public class ConversationController {
    private final ConversationApi conversations;

    ConversationController(ConversationApi conversations){
        this.conversations = conversations;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ConversationSummary create(@Valid @RequestBody CreateConversationRequest request){
        return conversations.create(request.creator(), request.participants());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ProblemDetail handleBadRequest(IllegalArgumentException ex){
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.getMessage());
    }
}
