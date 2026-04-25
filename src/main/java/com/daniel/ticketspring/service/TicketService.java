package com.daniel.ticketspring.service;

import com.daniel.ticketspring.dto.TicketDTO;
import com.daniel.ticketspring.model.Ticket;
import com.daniel.ticketspring.model.TicketPriority;
import com.daniel.ticketspring.model.TicketState;
import com.daniel.ticketspring.model.User;
import com.daniel.ticketspring.repository.TicketRepository;
import com.daniel.ticketspring.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketService {

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private UserRepository userRepository;

    public Ticket createTicket(TicketDTO dto){
        User user = userRepository.findById(dto.getUserId()).orElseThrow(()-> new RuntimeException("User not found"));
        Ticket ticket = new Ticket();
        //!true o !false
        if(!user.isActive()){
            throw new RuntimeException("The user is not active");
        }
        if(dto.getDescription().isEmpty()){
            throw new RuntimeException("The description must contain something");
        }

        ticket.setState(TicketState.ABIERTO);
        ticket.setPriority(dto.getPriority());
        ticket.setDescription(dto.getDescription());
        ticket.setUser(user);
        return ticketRepository.save(ticket);
    }

    public Ticket updateTicketState(Integer id){
        Ticket ticket = ticketRepository.findById(id).orElseThrow(() -> new RuntimeException("The ticket doesn't exist"));
        if(ticket.getState() == TicketState.ABIERTO){
            ticket.setState(TicketState.EN_PROCESO);
        }
        else if(ticket.getState() == TicketState.EN_PROCESO){
            ticket.setState(TicketState.CERRADO);
        }else if(ticket.getState() == TicketState.CERRADO){
            throw  new RuntimeException("The ticket is already closed");
        }else {
            throw new RuntimeException("The change can't be applied");
        }
        return ticketRepository.save(ticket);
    }

    public Ticket changePriority(Integer id, TicketPriority priority){
        Ticket ticket = ticketRepository.findById(id).orElseThrow(() -> new RuntimeException("The ticket doesn't exist"));
        if(ticket.getState() == TicketState.CERRADO) throw new RuntimeException("the ticket is already closed");
        ticket.setPriority(priority);
        return ticketRepository.save(ticket);
    }

    public List<Ticket> findByUserId(Integer id){
        return ticketRepository.findByUserId(id);
    }

}
