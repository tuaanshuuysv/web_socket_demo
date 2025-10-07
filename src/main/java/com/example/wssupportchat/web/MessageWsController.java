package com.example.wssupportchat.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Controller;

import com.example.wssupportchat.dto.MessagePayload;
import com.example.wssupportchat.service.ChatService;

@Controller
public class MessageWsController {
    private final ChatService chatService;

    @Autowired
    public MessageWsController(ChatService chatService) {
        this.chatService = chatService;
    }

    // Clients send to /app/support/{ticketId}/send
    @MessageMapping("/support/{ticketId}/send")
    public void handleMessage(@DestinationVariable Long ticketId, @Payload MessagePayload payload) {
        payload.setTicketId(ticketId);
        chatService.sendToTicket(payload);
    }
}
