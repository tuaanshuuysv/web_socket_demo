package com.example.wssupportchat.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.wssupportchat.model.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Long> {}
