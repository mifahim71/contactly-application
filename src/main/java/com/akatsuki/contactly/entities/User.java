package com.akatsuki.contactly.entities;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import com.akatsuki.contactly.helpers.Provider;
import com.akatsuki.contactly.services.UserService;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class User implements UserDetails {

    
    @Id
    private String userId;
    @Column(nullable=false)
    private String profileName;
    @Getter(AccessLevel.NONE)
    private String password;
    @Column(nullable = false, unique = true)
    private String email;
    @Column(length=1000)
    private String about;
    private String profilePic;
    private String phoneNumber;
    private String cloudinaryPublicUrl;

    private boolean enabled = false;
    private boolean emailVerified = false;
    private boolean phoneVerified = false;

    private Provider provider;
    private String providerId;

    private String emailToken;


    @OneToMany(mappedBy="user", cascade = CascadeType.ALL, fetch=FetchType.EAGER, orphanRemoval=true)
    private List<Contacts> contacts = new ArrayList<>();

    @ElementCollection(fetch = FetchType.EAGER)
    List<String> roleList = new ArrayList<>();
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return roleList.stream().map(SimpleGrantedAuthority::new).collect(Collectors.toList());
    }

    @Override
    public String getPassword() {
        return this.password;
    }

    @Override
    public String getUsername() {
        return this.email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return UserDetails.super.isAccountNonExpired();
    }

    @Override
    public boolean isAccountNonLocked() {
        return UserDetails.super.isAccountNonLocked();
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return UserDetails.super.isCredentialsNonExpired();
    }

    @Override
    public boolean isEnabled() {
        return this.enabled;
    }

    public boolean isEmpty() {
        return false;
    }
}
