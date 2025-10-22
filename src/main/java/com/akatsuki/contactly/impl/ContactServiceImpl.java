package com.akatsuki.contactly.impl;

import com.akatsuki.contactly.entities.Contacts;
import com.akatsuki.contactly.entities.User;
import com.akatsuki.contactly.forms.ContactForm;
import com.akatsuki.contactly.repository.ContactRepository;
import com.akatsuki.contactly.services.ContactService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
@AllArgsConstructor
public class ContactServiceImpl implements ContactService {

    private ContactRepository contactRepository;

    private ImageServiceImpl imageService;
    
    @Override
    public Contacts save(Contacts contact) {
        String contactId = UUID.randomUUID().toString();
        contact.setContactsId(contactId);
        contactRepository.save(contact);
        return contact;
    }

    @Override
    public Contacts update(String contactId, ContactForm contactForm) {

        Contacts oldContact = contactRepository.findById(contactId).orElseThrow(() -> new UsernameNotFoundException("user not found"));

        if(StringUtils.hasText(contactForm.getName()) && !Objects.equals(contactForm.getName(), oldContact.getContactName())){
            oldContact.setContactName(contactForm.getName());
        }

        if(StringUtils.hasText(contactForm.getEmail()) && !Objects.equals(contactForm.getEmail(), oldContact.getEmail())){
            oldContact.setEmail(contactForm.getEmail());
        }

        if(StringUtils.hasText(contactForm.getPhoneNumber()) && !Objects.equals(contactForm.getPhoneNumber(), oldContact.getPhoneNumber())){
            oldContact.setPhoneNumber(contactForm.getPhoneNumber());
        }

        if(StringUtils.hasText(contactForm.getDescription()) && !Objects.equals(contactForm.getDescription(), oldContact.getDescription())){
            oldContact.setDescription(contactForm.getDescription());
        }

        if(StringUtils.hasText(contactForm.getAddress()) && !Objects.equals(contactForm.getAddress(), oldContact.getAddress())){
            oldContact.setAddress(contactForm.getAddress());
        }



        if (contactForm.getContactImage() != null && !contactForm.getContactImage().isEmpty()) {
            String publicUrl = UUID.randomUUID().toString();
            String fileUrl = imageService.uploadImage(contactForm.getContactImage(), publicUrl);
            oldContact.setPicture(fileUrl);
            oldContact.setCloudinaryPublicUrl(publicUrl);
        } else {
            // keep the existing values
            oldContact.setPicture(oldContact.getPicture());
            oldContact.setCloudinaryPublicUrl(oldContact.getCloudinaryPublicUrl());
        }

        oldContact.setFavourites(contactForm.isFavourite());


        return contactRepository.save(oldContact);
    }

    @Override
    public List<Contacts> getAll() {
        return contactRepository.findAll();
    }

    @Override
    public Contacts getById(String id) {
        return contactRepository.getReferenceById(id);
    }

    @Override
    @Transactional
    public void delete(String id) {
        contactRepository.deleteUsingId(id);
    }

    @Override
    public Page<Contacts> searchByName(String nameKeyword, int size, int page, String sortBy, User user) {

        Sort sort = Sort.by(sortBy).ascending();
        PageRequest pageRequest = PageRequest.of(page, size, sort);
        return contactRepository.searchContactsByKeywordAndUser(nameKeyword, user, pageRequest);
    }

    @Override
    public List<Contacts> getByUserId(String userId) {
        return contactRepository.findByUserId(userId);
    }

    @Override
    public Page<Contacts> getByUser(User user, int page, int size, String sortField) {

        Sort sort = Sort.by(sortField).ascending();
        PageRequest pageAble = PageRequest.of(page, size, sort);
        return contactRepository.findByUser(user,pageAble);
    }

    @Override
    public Page<Contacts> getFavouriteContacts(User user, int page, int size, String sortFiled){

        Sort sort = Sort.by(sortFiled).ascending();
        PageRequest pageAble = PageRequest.of(page, size, sort);
        return contactRepository.findByUserAndFavouritesTrue(user, pageAble);
    }


}
