package com.anka.SupportTicketApplication.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.anka.SupportTicketApplication.config.JwtUtil;
import com.anka.SupportTicketApplication.exception.ForbiddenException;
import com.anka.SupportTicketApplication.exception.NotFoundException;
import com.anka.SupportTicketApplication.exception.UnauthorizedException;
import com.anka.SupportTicketApplication.model.Status;
import com.anka.SupportTicketApplication.model.Ticket;
import com.anka.SupportTicketApplication.model.User;
import com.anka.SupportTicketApplication.repository.TicketRepository;
import com.anka.SupportTicketApplication.repository.UserRepository;

@Service
public class TicketService {

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    private String extractToken(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new UnauthorizedException("Token missing or invalid");
        }
        return authHeader.substring(7);
    }

    public List<Ticket> getTickets(String authHeader) {

        String token = extractToken(authHeader);

        Long userId = jwtUtil.extractUserId(token);
        String role = jwtUtil.extractRole(token);

        if (role.equals("ADMIN")) {
            return ticketRepository.findAll();
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new NotFoundException("User not found"));

        return ticketRepository.findByCreatedBy(user);
    }

    public Ticket createTicket(Ticket ticket, String authHeader) {

        String token = extractToken(authHeader);

        Long userId = jwtUtil.extractUserId(token);

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new NotFoundException("User not found"));

        ticket.setCreatedBy(user);
        ticket.setStatus(Status.OPEN);

        return ticketRepository.save(ticket);
    }

    public Ticket getTicketById(Long ticketId, String authHeader) {

        String token = extractToken(authHeader);

        Long userId = jwtUtil.extractUserId(token);
        String role = jwtUtil.extractRole(token);

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() ->
                        new NotFoundException("Ticket not found"));

        if (role.equals("ADMIN")) {
            return ticket;
        }

        if (!ticket.getCreatedBy().getId().equals(userId)) {
            throw new ForbiddenException("Access denied");
        }

        return ticket;
    }

    public Ticket updateTicket(Long ticketId, Ticket updatedTicket, String authHeader) {

        String token = extractToken(authHeader);

        String role = jwtUtil.extractRole(token);

        if (!role.equals("ADMIN")) {
            throw new ForbiddenException("Only admin can update tickets");
        }

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() ->
                        new NotFoundException("Ticket not found"));

        ticket.setStatus(updatedTicket.getStatus());
        ticket.setPriority(updatedTicket.getPriority());

        return ticketRepository.save(ticket);
    }

    public String deleteTicket(Long ticketId, String authHeader) {

        String token = extractToken(authHeader);

        Long userId = jwtUtil.extractUserId(token);
        String role = jwtUtil.extractRole(token);

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() ->
                        new NotFoundException("Ticket not found"));

        if (role.equals("ADMIN")) {
            ticketRepository.delete(ticket);
            return "Ticket deleted by admin";
        }

        if (!ticket.getCreatedBy().getId().equals(userId)) {
            throw new ForbiddenException("You cannot delete this ticket");
        }

        if (ticket.getStatus() != Status.OPEN) {
            throw new ForbiddenException("Only OPEN tickets can be deleted");
        }

        ticketRepository.delete(ticket);
        return "Ticket deleted successfully";
    }
}
