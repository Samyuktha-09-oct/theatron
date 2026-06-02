// src/main/java/com/dramaclub/ticketbooking/controller/PlayController.java
package com.dramaclub.ticketbooking.controller;

import com.dramaclub.ticketbooking.dto.PlayDTO;
import com.dramaclub.ticketbooking.dto.PerformanceDTO;
import com.dramaclub.ticketbooking.service.PlayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/plays")
@CrossOrigin(origins = "http://localhost:3000")
public class PlayController {

    @Autowired
    private PlayService playService;

    @GetMapping
    public ResponseEntity<List<PlayDTO>> getAllPlays() {
        return ResponseEntity.ok(playService.getAllPlays());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlayDTO> getPlayById(@PathVariable Long id) {
        return ResponseEntity.ok(playService.getPlayById(id));
    }

    @GetMapping("/{id}/performances")
    public ResponseEntity<List<PerformanceDTO>> getPerformancesByPlay(@PathVariable Long id) {
        return ResponseEntity.ok(playService.getPerformancesByPlayId(id));
    }
}
