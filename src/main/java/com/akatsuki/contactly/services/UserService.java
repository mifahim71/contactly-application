package com.akatsuki.contactly.services;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;

import com.akatsuki.contactly.entities.User;
import org.springframework.stereotype.Service;

@Service
public interface UserService {
    
    ResponseEntity<?> saveUser(User user);

    void saveExistedUser(User user);

    Optional<User> getUserById(String userId);

    Optional<User> updateUser(User user);

    void deleteUser(User user);

    boolean isUserExist(String UserId);

    boolean isUserExistByEmail(String email);

    List<User> getAllUser();

    User getUserByEmail(String email);

    User findByEmailToken(String token);
}
