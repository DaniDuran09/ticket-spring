package com.daniel.ticketspring.repository;

import com.daniel.ticketspring.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Integer> {
    public List<Ticket> findByUserId(Integer id);
}
