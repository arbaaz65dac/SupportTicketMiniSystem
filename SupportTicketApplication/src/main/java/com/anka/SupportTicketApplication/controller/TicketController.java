package com.anka.SupportTicketApplication.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.anka.SupportTicketApplication.model.Ticket;
import com.anka.SupportTicketApplication.service.TicketService;

@RestController
@RequestMapping("/tickets")
@CrossOrigin(origins = "http://localhost:5173")
public class TicketController {

    @Autowired
    private TicketService ticketService;

    @GetMapping
    public List<Ticket> getTickets(
            @RequestHeader("Authorization") String authHeader) {

        return ticketService.getTickets(authHeader);
    }
    
    @GetMapping("/{id}")
    public Ticket getTicketById(
            @PathVariable Long id,
            @RequestHeader("Authorization") String authHeader) {

        return ticketService.getTicketById(id, authHeader);
    }
    
    @PostMapping
    public Ticket createTicket(
            @RequestBody Ticket ticket,
            @RequestHeader("Authorization") String authHeader) {

        return ticketService.createTicket(ticket, authHeader);
    }
    
    @PatchMapping("/{id}")
    public Ticket updateTicket(
            @PathVariable Long id,
            @RequestBody Ticket ticket,
            @RequestHeader("Authorization") String authHeader) {

        return ticketService.updateTicket(id, ticket, authHeader);
    }
    
    @DeleteMapping("/{id}")
    public String deleteTicket(
            @PathVariable Long id,
            @RequestHeader("Authorization") String authHeader) {

        return ticketService.deleteTicket(id, authHeader);
    }

}