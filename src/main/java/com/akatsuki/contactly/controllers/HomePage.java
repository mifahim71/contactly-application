package com.akatsuki.contactly.controllers;

import com.akatsuki.contactly.impl.EmailServiceImpl;
import com.akatsuki.contactly.services.ImageService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.akatsuki.contactly.entities.User;
import com.akatsuki.contactly.forms.UserForm;
import com.akatsuki.contactly.impl.UserServiceImpl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;


@Controller
@Slf4j
public class HomePage {

    @Autowired
    private UserServiceImpl userServiceImpl;

    @Autowired
    private EmailServiceImpl emailService;

    @Autowired
    private ImageService imageService;

    @RequestMapping("/login")
    public String loginPage(@RequestParam(value = "error", required = false) String error,
                            @RequestParam(value = "disabled", required = false) String disabled,
                            @RequestParam(value = "enabled", required = false) String enabled,
                            @RequestParam(value = "logout", required = false) String logout,
                            Model model){

        if (error != null) {
            model.addAttribute("message", "Invalid email or password");
            model.addAttribute("color","dark:text-red-400");
        }
        if (disabled != null) {
            model.addAttribute("message", "Check your email to enable your account");
            model.addAttribute("color","dark:text-blue-400");
        }
        if (enabled != null) {
            model.addAttribute("message", "Email Verified Successfully, Login Now");
            model.addAttribute("color","dark:text-green-400");
        }

        return "login";
    }

    @RequestMapping("/register")
    public String register(Model model){
        // model.addAttribute()
        UserForm userForm = new UserForm();
        model.addAttribute("userForm", userForm);
        return "register";
    }

    @GetMapping("/")
    public String mainPage(){
        return "redirect:home";
    }
    
    
    
    @PostMapping("/do-register")
    public String doRegister(@Valid @ModelAttribute UserForm userForm, BindingResult bindingResult, RedirectAttributes redirectAttributes){

        if(bindingResult.hasErrors()){
            return "register";
        }

        String token = UUID.randomUUID().toString();

        User user = new User();

        if (userForm.getUserImage() != null && !userForm.getUserImage().isEmpty()) {
            String publicUrl = UUID.randomUUID().toString();
            String fileUrl = imageService.uploadImage(userForm.getUserImage(), publicUrl);
            user.setProfilePic(fileUrl);
            user.setCloudinaryPublicUrl(publicUrl);
        }

        user.setProfileName(userForm.getUserName());
        user.setEmail(userForm.getEmail());
        user.setPassword(userForm.getPassword());
        user.setAbout(userForm.getAbout());
        user.setPhoneNumber(userForm.getPhoneNumber());
        user.setEmailToken(token);

        
        userServiceImpl.saveUser(user);

        String link = "http://localhost:8081/auth/verify-email?token="+token;

        emailService.sendEmail(userForm.getEmail(),"Verify Your Account",link);

        redirectAttributes.addFlashAttribute("message","Registration Successful, Check Your Email to Verify the Account");
        redirectAttributes.addFlashAttribute("color","dark:text-blue-400");

        return "redirect:register";
    }

}
