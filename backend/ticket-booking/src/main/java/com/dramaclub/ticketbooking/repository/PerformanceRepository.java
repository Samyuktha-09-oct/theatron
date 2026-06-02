// src/main/java/com/dramaclub/ticketbooking/repository/PerformanceRepository.java
package com.dramaclub.ticketbooking.repository;

import com.dramaclub.ticketbooking.entity.Performance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PerformanceRepository extends JpaRepository<Performance, Long> {
    List<Performance> findByPlayId(Long playId);
    
    @Query("SELECT p FROM Performance p WHERE p.play.id = :playId AND p.performanceDate >= CURRENT_DATE")
    List<Performance> findUpcomingPerformancesByPlayId(@Param("playId") Long playId);
}
