package com.akatsuki.contactly.controllers;

import com.akatsuki.contactly.entities.User;
import com.akatsuki.contactly.impl.UserServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Controller
@RequestMapping("/auth")
@Slf4j
public class AuthController {

    @Autowired
    private UserServiceImpl userService;

    @GetMapping("/verify-email")
    public String emailVerification(@RequestParam("token") String token){

        User user = userService.findByEmailToken(token);

        if(user != null){
            log.info("name from verification: {}",user.getProfileName());
            log.info("email from verification: {}",user.getEmail());
            log.info("phone from verification: {}",user.getPhoneNumber());
            log.info("about from verification: {}",user.getAbout());


            user.setEnabled(true);

            userService.saveExistedUser(user);
            return "redirect:/login?enabled=true";
        }


        return "redirect:/login?disabled=true";

    }
}
