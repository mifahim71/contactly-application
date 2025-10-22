package com.akatsuki.contactly.controllers;

import com.akatsuki.contactly.entities.User;
import com.akatsuki.contactly.helpers.Helper;
import com.akatsuki.contactly.impl.UserServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
@Slf4j
public class RootController {
    @Autowired
    private Helper helper;

    @Autowired
    private UserServiceImpl userService;

    @ModelAttribute
    public void addUserInformation(Model model){

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if(authentication == null) return;
        String email = helper.getEmail(authentication);

        User user = userService.getUserByEmail(email);

        model.addAttribute("userLogged",user);
    }
}
