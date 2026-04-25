package com.daniel.ticketspring.repository;

import com.daniel.ticketspring.model.Ticket;
import com.daniel.ticketspring.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Integer> {
}
