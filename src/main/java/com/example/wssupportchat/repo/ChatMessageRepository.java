package com.example.wssupportchat.repo;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.wssupportchat.model.ChatMessage;
import com.example.wssupportchat.model.Ticket;

public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {
    List<ChatMessage> findByTicketOrderBySentAtAsc(Ticket ticket);
}
