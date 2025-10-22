package com.akatsuki.contactly.impl;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.akatsuki.contactly.entities.User;
import com.akatsuki.contactly.repository.UserRepository;
import com.akatsuki.contactly.services.UserService;

@Service
public class UserServiceImpl implements UserService{


    @Autowired
    private UserRepository userRepository;
    private Optional<User> byId;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public ResponseEntity<?> saveUser(User user) {
        try {
            String userId = UUID.randomUUID().toString();
            user.setUserId(userId);
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setRoleList(List.of("ROLE_USER"));
            userRepository.save(user);
            return new ResponseEntity<>(user, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @Override
    @Transactional
    public void saveExistedUser(User user) {
        userRepository.save(user);
    }

    @Override
    public Optional<User> getUserById(String userId){
        return userRepository.findById(userId);
    }

    @Override
    public Optional<User> updateUser(User user) {
       Optional<User> oldUserOpt = userRepository.findById(user.getUserId());
       if(oldUserOpt.isPresent()){
            User oldUser = oldUserOpt.get();
            if (user.getEmail() != null && !user.getEmail().isEmpty()) {
                oldUser.setEmail(user.getEmail());
            }
            if (user.getPassword() != null && !user.getPassword().isEmpty()) {
                oldUser.setPassword(user.getPassword());
            }
            if (user.getAbout() != null && !user.getAbout().isEmpty()) {
                oldUser.setAbout(user.getAbout());
            }
            if (user.getPhoneNumber() != null && !user.getPhoneNumber().isEmpty()) {
                oldUser.setPhoneNumber(user.getPhoneNumber());
            }
            if (user.getContacts() != null && !user.getContacts().isEmpty()) {
                oldUser.setContacts(user.getContacts());
            }
            if (user.getProfilePic() != null && !user.getProfilePic().isEmpty()) {
                oldUser.setProfilePic(user.getProfilePic());
            }
            userRepository.save(oldUser);
       }

       
       return oldUserOpt;
    }

    @Override
    public void deleteUser(User user) {
        Optional<User> newUserOpt = userRepository.findById(user.getUserId());
        if(newUserOpt.isPresent()){
            User user2 = newUserOpt.get();
            userRepository.delete(user2);
        }
    }

    @Override
    public boolean isUserExist(String UserId) {
        Optional<User> newUserOpt = userRepository.findById(UserId);
        return newUserOpt.isPresent();
    }

    @Override
    public boolean isUserExistByEmail(String email) {
        Optional<User> users = userRepository.findByEmail(email);
        return users.isPresent();
    }

    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email).orElse(null);
    }

    @Override
    public User findByEmailToken(String token) {

        return userRepository.findByEmailToken(token).orElse(null);
    }

}
