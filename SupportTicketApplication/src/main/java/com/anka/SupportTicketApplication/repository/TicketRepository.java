package com.anka.SupportTicketApplication.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import com.anka.SupportTicketApplication.model.Ticket;
import com.anka.SupportTicketApplication.model.User;

@EnableJpaRepositories
public interface TicketRepository extends JpaRepository<Ticket, Long> {

    List<Ticket> findByCreatedBy(User user);
}
