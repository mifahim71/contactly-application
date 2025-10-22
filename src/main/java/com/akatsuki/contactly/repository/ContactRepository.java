package com.akatsuki.contactly.repository;

import com.akatsuki.contactly.entities.Contacts;
import com.akatsuki.contactly.entities.User;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContactRepository extends JpaRepository<Contacts, String> {
    Page<Contacts> findByUser(User user, Pageable pageable);


    Page<Contacts> findByUserAndFavouritesTrue(User user, Pageable pageable);

    Page<Contacts> findByContactNameContainingAndUser(String nameKeyword, User user, Pageable pageable);

    Page<Contacts> findByContactNameContaining(String nameKeyword, Pageable pageable);

    @Query("SELECT c FROM Contacts c " +
            "WHERE c.user = :user " +
            "AND (c.contactName LIKE %:keyword% OR c.email LIKE %:keyword% OR c.PhoneNumber LIKE %:keyword%)")
    Page<Contacts> searchContactsByKeywordAndUser(
            @Param("keyword") String keyword,
            @Param("user") User user,
            Pageable pageable
    );

    @Query("SELECT c FROM Contacts c WHERE c.user.id = :userId")
    List<Contacts> findByUserId(@Param("userId") String userId);

    @Modifying
    @Transactional
    @Query("DELETE FROM Contacts c WHERE c.contactsId = :id")
    void deleteUsingId(@Param("id") String id);
}
