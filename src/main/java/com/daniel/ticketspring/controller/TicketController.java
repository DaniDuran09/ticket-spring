package com.daniel.ticketspring.controller;

import com.daniel.ticketspring.dto.TicketDTO;
import com.daniel.ticketspring.model.Ticket;
import com.daniel.ticketspring.model.TicketPriority;
import com.daniel.ticketspring.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("/tickets")
public class TicketController {
    @Autowired
    private TicketService ticketService;

    @PostMapping("/createTicket")
    public Ticket createTicket(@RequestBody TicketDTO dto){
        return ticketService.createTicket(dto);
    }

    @PutMapping("/updateState/{id}")
    public Ticket updateTicketState(@PathVariable Integer id){
        return ticketService.updateTicketState(id);
    }

    @PutMapping("/updatePriority/{id}/{priority}")
    public Ticket changePriority(@PathVariable Integer id,@PathVariable TicketPriority priority){
        return ticketService.changePriority(id,priority);
    }

    @GetMapping("/findByUser/{id}")
    public List<Ticket> findByUserId(@PathVariable Integer id){
        return ticketService.findByUserId(id);
    }

}
