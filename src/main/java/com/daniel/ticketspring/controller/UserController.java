package com.daniel.ticketspring.controller;

import com.daniel.ticketspring.model.User;
import com.daniel.ticketspring.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PutMapping("/enable/{id}")
    public User enableUser(@PathVariable Integer id){
        return userService.emableUser(id);
    }
}
