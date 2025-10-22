package com.akatsuki.contactly.controllers;

import com.akatsuki.contactly.entities.Contacts;
import com.akatsuki.contactly.entities.User;
import com.akatsuki.contactly.forms.ContactForm;
import com.akatsuki.contactly.forms.EmailForm;
import com.akatsuki.contactly.helpers.Helper;
import com.akatsuki.contactly.impl.ContactServiceImpl;
import com.akatsuki.contactly.impl.UserServiceImpl;
import com.akatsuki.contactly.repository.ContactRepository;
import com.akatsuki.contactly.services.EmailService;
import com.akatsuki.contactly.services.ImageService;
import com.lowagie.text.*;
import com.lowagie.text.Font;
import com.lowagie.text.Image;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.awt.*;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.UUID;
import java.util.function.BiConsumer;

@Controller
@RequestMapping("/user/contacts")
@Slf4j
@AllArgsConstructor
public class ContactController {



    private ContactServiceImpl contactService;

    private ContactRepository contactRepository;

    private Helper helper;

    private UserServiceImpl userService;

    private ImageService imageService;

    private EmailService emailService;

    @RequestMapping("/add")
    public String addContacts(Model model){
        ContactForm contactForm = new ContactForm();
        model.addAttribute("contactForm",contactForm);
        return "add_contact";
    }

    @PostMapping("/add")
    public String postContacts(@Valid @ModelAttribute ContactForm contactForm, BindingResult bindingResult, RedirectAttributes redirectAttributes){

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if(bindingResult.hasErrors()){
            return "add_contact";
        }

        String email = helper.getEmail(authentication);
        User user = userService.getUserByEmail(email);


        Contacts contacts = new Contacts();

        if (contactForm.getContactImage() != null && !contactForm.getContactImage().isEmpty()) {
            String publicUrl = UUID.randomUUID().toString();
            String fileUrl = imageService.uploadImage(contactForm.getContactImage(), publicUrl);
            contacts.setPicture(fileUrl);
            contacts.setCloudinaryPublicUrl(publicUrl);
        }



        contacts.setContactName(contactForm.getName());
        contacts.setEmail(contactForm.getEmail());
        contacts.setAddress(contactForm.getAddress());
        contacts.setPhoneNumber(contactForm.getPhoneNumber());
        contacts.setFavourites(contactForm.isFavourite());
        contacts.setDescription(contactForm.getDescription());
        contacts.setUser(user);

        contactService.save(contacts);
        redirectAttributes.addFlashAttribute("message","Contact Saved Successfully");
        return "redirect:/user/contacts/add";
    }

    @GetMapping
    public String contactsPage(@RequestParam(value = "page", defaultValue = "0") int page,
                               @RequestParam(value = "size", defaultValue = "4") int size,
                               @RequestParam(value = "sortField", defaultValue = "contactName") String sortField,
                               Model model)
    {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = helper.getEmail(authentication);
        User user = userService.getUserByEmail(email);
        Page<Contacts> contactList = contactService.getByUser(user, page, size, sortField);
        model.addAttribute("contactList",contactList);

        return "contacts";
    }

    @GetMapping("/favourites")
    public String favouriteContacts(@RequestParam(value = "page", defaultValue = "0") int page,
                               @RequestParam(value = "size", defaultValue = "4") int size,
                               @RequestParam(value = "sortField", defaultValue = "contactName") String sortField,
                               Model model)
    {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = helper.getEmail(authentication);
        User user = userService.getUserByEmail(email);
        Page<Contacts> contactList = contactService.getFavouriteContacts(user, page, size, sortField);
        model.addAttribute("contactList",contactList);

        return "favourite_contacts";
    }


    @GetMapping("/search")
    public String search(@RequestParam(value = "keyword") String value,
                         @RequestParam(value = "size", defaultValue = "4") int size,
                         @RequestParam(value = "page", defaultValue = "0") int page,
                         @RequestParam(value = "sortField", defaultValue = "contactName") String sortField,
                         Model model){

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String email = helper.getEmail(authentication);
        User user = userService.getUserByEmail(email);

        Page<Contacts> contacts = contactService.searchByName(value, size, page, sortField, user);
        model.addAttribute("contactList",contacts);
        model.addAttribute("keyword", value);
        
        return "search";
    }


    @GetMapping("/showContacts/{contactId}")
    public String showContactsPage(@PathVariable String contactId, Model model) {
        Contacts contact = contactService.getById(contactId);
        model.addAttribute("contact", contact);
        return "showContacts";
    }

    @GetMapping("/delete/{contactId}")
    public String deleteContact(@PathVariable("contactId") String contactId){

        log.info("deleting contact with Id: {}", contactId);
        log.info("deleting contact with Id: {}", contactId);
        log.info("deleting contact with Id: {}", contactId);
        log.info("deleting contact with Id: {}", contactId);
        log.info("deleting contact with Id: {}", contactId);
        log.info("deleting contact with Id: {}", contactId);
        log.info("deleting contact with Id: {}", contactId);
        log.info("deleting contact with Id: {}", contactId);
        log.info("deleting contact with Id: {}", contactId);
        log.info("deleting contact with Id: {}", contactId);
        log.info("deleting contact with Id: {}", contactId);
        log.info("deleting contact with Id: {}", contactId);
        contactService.delete(contactId);
        return "redirect:/user/contacts";
    }

    @GetMapping("/update/{contactId}")
    public String updateContactView(@PathVariable("contactId") String contactId, Model model){

        Contacts contact = contactService.getById(contactId);

        ContactForm contactForm = new ContactForm();

        contactForm.setFavourite(contact.isFavourites());
        contactForm.setName(contact.getContactName());
        contactForm.setEmail(contact.getEmail());
        contactForm.setAddress(contact.getAddress());
        contactForm.setDescription(contact.getDescription());
        contactForm.setPhoneNumber(contact.getPhoneNumber());
        contactForm.setPicture(contact.getPicture());

        model.addAttribute("contactForm", contactForm);
        model.addAttribute("contactId", contactId);



        return "update_contact_view";
    }

    @PostMapping("/update/{contactId}")
    public String updateContact(@PathVariable("contactId") String contactId, @ModelAttribute ContactForm contactForm, Model model){


        contactService.update(contactId, contactForm);
        return "redirect:/user/contacts";
    }

    @GetMapping("/send-email/{id}")
    public String emailPage(@PathVariable("id") String id, Model model){

        Contacts contact = contactService.getById(id);
        model.addAttribute("contact", contact);
        return "email_page";
    }


    @PostMapping("/send-email/{id}")
    public String sendEmail(@PathVariable("id") String id,
                            @ModelAttribute EmailForm emailForm,
                            RedirectAttributes redirectAttributes) {

        Contacts contact = contactService.getById(id);

        try {
            emailService.sendEmail(contact.getEmail(), emailForm.getSubject(), emailForm.getMessage());

            redirectAttributes.addFlashAttribute("success",
                    "Email sent to " + contact.getContactName());
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error",
                    "Failed to send email: " + e.getMessage());
        }

        return "redirect:/user/contacts"; // after sending, go back to contacts list
    }


    @GetMapping("/{id}/export-pdf")
    public void exportContactToPdf(@PathVariable String id, HttpServletResponse response) throws IOException {
        Contacts contact = contactService.getById(id);

        // Set response headers
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=" + contact.getContactName() + ".pdf");

        // Create OpenPDF document
        com.lowagie.text.Document document = new com.lowagie.text.Document();
        PdfWriter.getInstance(document, response.getOutputStream());

        document.open();

        // Title
        Font titleFont = new Font(Font.HELVETICA, 20, Font.BOLD);
        Paragraph title = new Paragraph("Contact Details", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        title.setSpacingAfter(20);
        document.add(title);

        // Add profile image if available
        if (contact.getPicture() != null && !contact.getPicture().isEmpty()) {
            try {
                Image img = Image.getInstance(new URL(contact.getPicture()));
                img.scaleToFit(100, 100);
                img.setAlignment(Element.ALIGN_CENTER);
                img.setSpacingAfter(20);
                document.add(img);
            } catch (Exception e) {
                // ignore if image fails
            }
        }

        // Contact info table
        PdfPTable table = new PdfPTable(2); // 2 columns
        table.setWidthPercentage(100);
        table.setSpacingBefore(10f);
        table.setSpacingAfter(10f);

        // Helper method to add a row
         BiConsumer<String, String> addRow = (key, value) -> {
            PdfPCell cell1 = new PdfPCell(new Phrase(key));
            cell1.setBackgroundColor(Color.LIGHT_GRAY);
            cell1.setPadding(5);
            PdfPCell cell2 = new PdfPCell(new Phrase(value != null ? value : ""));
            cell2.setPadding(5);
            table.addCell(cell1);
            table.addCell(cell2);
        };

        addRow.accept("Name", contact.getContactName());
        addRow.accept("Email", contact.getEmail());
        addRow.accept("Phone", contact.getPhoneNumber());
        addRow.accept("Address", contact.getAddress());
        addRow.accept("Description", contact.getDescription());

        document.add(table);

        document.close();
    }

}
