package com.example.wssupportchat.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import com.example.wssupportchat.dto.MessagePayload;
import com.example.wssupportchat.model.ChatMessage;
import com.example.wssupportchat.model.Ticket;
import com.example.wssupportchat.model.User;
import com.example.wssupportchat.repo.ChatMessageRepository;
import com.example.wssupportchat.repo.TicketRepository;
import com.example.wssupportchat.repo.UserRepository;

@Service
public class ChatService {
    private final SimpMessagingTemplate messagingTemplate;
    private final TicketRepository ticketRepo;
    private final ChatMessageRepository msgRepo;
    private final UserRepository userRepo;

    @Autowired
    public ChatService(SimpMessagingTemplate messagingTemplate,
                       TicketRepository ticketRepo,
                       ChatMessageRepository msgRepo,
                       UserRepository userRepo) {
        this.messagingTemplate = messagingTemplate;
        this.ticketRepo = ticketRepo;
        this.msgRepo = msgRepo;
        this.userRepo = userRepo;
    }

    public void sendToTicket(MessagePayload payload) {
        Ticket t = ticketRepo.findById(payload.getTicketId())
            .orElseThrow(() -> new IllegalArgumentException("Ticket not found"));

        User sender = userRepo.findByUsername(payload.getFrom()).orElse(null);

        ChatMessage saved = new ChatMessage();
        saved.setTicket(t);
        saved.setSender(sender);
        saved.setContent(payload.getContent());
        saved.setSentAt(LocalDateTime.now());
        saved.setType(ChatMessage.Type.TEXT);
        msgRepo.save(saved);

        String destination = "/topic/support/" + t.getId();
        messagingTemplate.convertAndSend(destination, payload);
    }
}
