package com.daniel.ticketspring.service;

import com.daniel.ticketspring.model.User;
import com.daniel.ticketspring.repository.TicketRepository;
import com.daniel.ticketspring.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private UserRepository userRepository;

    public User emableUser(Integer id){
        User user = userRepository.findById(id).orElseThrow(()-> new RuntimeException("User not found"));
        user.setActive(false);
        return userRepository.save(user);
    }
}
