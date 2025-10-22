package com.akatsuki.contactly.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.akatsuki.contactly.entities.User;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, String>{
    Optional<User> findByEmail(String email);

    Optional<User> findByEmailToken(String token);
}
