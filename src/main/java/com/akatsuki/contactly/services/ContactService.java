package com.akatsuki.contactly.services;

import java.util.List;

import com.akatsuki.contactly.entities.Contacts;
import com.akatsuki.contactly.entities.User;
import com.akatsuki.contactly.forms.ContactForm;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public interface ContactService {
    // save contacts
    Contacts save(Contacts contact);

    // update contact
    Contacts update(String contactId, ContactForm contactForm);

    // get contacts
    List<Contacts> getAll();

    // get contact by id

    Contacts getById(String id);

    // delete contact

    void delete(String id);

    // search contact
    Page<Contacts> searchByName(String nameKeyword, int size, int page, String sortBy, User user);

    // get contacts by userId
    List<Contacts> getByUserId(String userId);

    Page<Contacts> getByUser(User user, int page, int size, String sortField);

    Page<Contacts> getFavouriteContacts(User user, int page, int size, String sortFiled);

}