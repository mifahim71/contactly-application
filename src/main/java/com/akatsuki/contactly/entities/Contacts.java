package com.akatsuki.contactly.entities;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Contacts {
    @Id
    private String contactsId;
    private String contactName;
    private String email;
    private String PhoneNumber;
    private String address;
    private String picture;
    private String description;
    private boolean favourites = false;
    private String cloudinaryPublicUrl;

    @ManyToOne
    @JsonIgnore
    private User user;

}
