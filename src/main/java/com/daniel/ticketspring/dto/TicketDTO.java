package com.daniel.ticketspring.dto;

import com.daniel.ticketspring.model.TicketPriority;
import com.daniel.ticketspring.model.User;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class TicketDTO {
    private Integer userId;
    private String description;
    private TicketPriority priority;
}
