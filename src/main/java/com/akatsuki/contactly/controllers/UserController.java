package com.akatsuki.contactly.controllers;

import com.akatsuki.contactly.entities.User;
import com.akatsuki.contactly.helpers.Helper;
import com.akatsuki.contactly.impl.UserServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/user")
@Slf4j
public class UserController {
    
    @Autowired
    private Helper helper;

    @Autowired
    private UserServiceImpl userService;

    @GetMapping("/profile")
    public String profile(Model model){

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = helper.getEmail(authentication);

        User user = userService.getUserByEmail(email);
        model.addAttribute("user", user);

        return "profile";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model){

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = helper.getEmail(authentication);

        User user = userService.getUserByEmail(email);
        int numberOfContacts = user.getContacts().size();
        model.addAttribute("totalContacts", numberOfContacts);
        return "dashboard";
    }
}
