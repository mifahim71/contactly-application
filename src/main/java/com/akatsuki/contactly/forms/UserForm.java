package com.akatsuki.contactly.forms;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserForm {
    @NotBlank(message = "user name is required")
    private String userName;
    @Email(message = "valid email required")
    @Size(min = 3, message = "")
    private String email;
    @Size(min = 8, max = 20, message = "at least 8 character required")
    private String password;
    @Size(min = 8, max = 15, message = "valid phoneNumber required")
    private String phoneNumber;
    private String about;
    private MultipartFile userImage;
}
