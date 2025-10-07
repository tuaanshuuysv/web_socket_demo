package com.example.wssupportchat.web;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.wssupportchat.model.Ticket;
import com.example.wssupportchat.model.User;
import com.example.wssupportchat.repo.TicketRepository;
import com.example.wssupportchat.repo.UserRepository;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {
    private final TicketRepository ticketRepo;
    private final UserRepository userRepo;

    @Autowired
    public TicketController(TicketRepository ticketRepo, UserRepository userRepo) {
        this.ticketRepo = ticketRepo;
        this.userRepo = userRepo;
    }

    @PostMapping("/open")
    public Ticket open(@RequestParam String subject, @RequestParam String customerUsername) {
        User customer = userRepo.findByUsername(customerUsername).orElse(null);
        if (customer == null) {
            customer = new User();
            customer.setUsername(customerUsername);
            customer.setDisplayName(customerUsername);
            customer.setRole(User.Role.CUSTOMER);
            customer = userRepo.save(customer);
        }

        Ticket t = new Ticket();
        t.setSubject(subject);
        t.setCustomer(customer);
        t.setStatus(Ticket.Status.OPEN);
        t.setCreatedAt(LocalDateTime.now());
        t.setUpdatedAt(LocalDateTime.now());
        return ticketRepo.save(t);
    }
}
