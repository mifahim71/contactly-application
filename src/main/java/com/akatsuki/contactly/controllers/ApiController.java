package com.akatsuki.contactly.controllers;

import com.akatsuki.contactly.entities.Contacts;
import com.akatsuki.contactly.services.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ApiController {

    @Autowired
    private ContactService contactService;

    @GetMapping("/contacts/{contactId}")
    public Contacts getById(@PathVariable String contactId){

        return contactService.getById(contactId);
    }
}
