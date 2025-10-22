package com.akatsuki.contactly.forms;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ContactForm {
    @NotBlank(message = "contact name required")
    private String name;

    @Email(message = "invalid email address")
    private String email;

    @NotBlank(message = "address is required")
    private String address;

    @Pattern(regexp = "^(?:\\+8801|01)[3-9]\\d{8}$", message = "invalid phone number")
    private String phoneNumber;

    private String description;

    private boolean favourite;

    private MultipartFile contactImage;

    private String picture;

    private String cloudinaryPublicUrl;
}
