// src/main/java/com/dramaclub/ticketbooking/service/PlayService.java
package com.dramaclub.ticketbooking.service;

import com.dramaclub.ticketbooking.dto.PlayDTO;
import com.dramaclub.ticketbooking.dto.PerformanceDTO;
import com.dramaclub.ticketbooking.entity.Play;
import com.dramaclub.ticketbooking.entity.Performance;
import com.dramaclub.ticketbooking.repository.PlayRepository;
import com.dramaclub.ticketbooking.repository.PerformanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PlayService {

    @Autowired
    private PlayRepository playRepository;

    @Autowired
    private PerformanceRepository performanceRepository;

    public List<PlayDTO> getAllPlays() {
        return playRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public PlayDTO getPlayById(Long id) {
        Play play = playRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Play not found with id: " + id));
        return convertToDTO(play);
    }

    public List<PerformanceDTO> getPerformancesByPlayId(Long playId) {
        return performanceRepository.findUpcomingPerformancesByPlayId(playId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private PlayDTO convertToDTO(Play play) {
        return new PlayDTO(
                play.getId(),
                play.getTitle(),
                play.getDescription(),
                play.getImageUrl(),
                play.getDuration(),
                play.getGenre(),
                play.getBasePrice()
        );
    }

    private PerformanceDTO convertToDTO(Performance performance) {
        return new PerformanceDTO(
                performance.getId(),
                performance.getPlay().getId(),
                performance.getPlay().getTitle(),
                performance.getPerformanceDate(),
                performance.getPerformanceTime(),
                performance.getTotalSeats(),
                performance.getAvailableSeats()
        );
    }
}
