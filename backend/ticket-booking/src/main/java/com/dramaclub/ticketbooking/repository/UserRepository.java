// src/main/java/com/dramaclub/ticketbooking/repository/UserRepository.java
package com.dramaclub.ticketbooking.repository;

import com.dramaclub.ticketbooking.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}
