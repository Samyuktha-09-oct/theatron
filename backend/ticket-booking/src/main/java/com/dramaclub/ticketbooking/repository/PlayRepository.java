// src/main/java/com/dramaclub/ticketbooking/repository/PlayRepository.java
package com.dramaclub.ticketbooking.repository;

import com.dramaclub.ticketbooking.entity.Play;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlayRepository extends JpaRepository<Play, Long> {
}
