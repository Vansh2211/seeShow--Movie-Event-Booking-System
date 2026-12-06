package com.seeshow.backend.controller;


import com.seeshow.backend.dto.theatre.TheatreRequest;
import com.seeshow.backend.dto.theatre.TheatreResponse;
import com.seeshow.backend.service.TheatreService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/theatres")
@RequiredArgsConstructor
public class TheatreController {
    private final TheatreService theatreService;

    //Admin only
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<TheatreResponse> createTheatre(
            @Valid @RequestBody TheatreRequest request
            ){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(theatreService.createTheatre(request));
    }

    @GetMapping
    public ResponseEntity<List<TheatreResponse>> getAllTheatres(){

        List<TheatreResponse> theatres = theatreService.getAllTheatres()
                .stream()
                .filter(TheatreResponse::active)
                .toList();

        return ResponseEntity.ok(theatres);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TheatreResponse> getTheatreById(
            @PathVariable Long id) {

        TheatreResponse theatre = theatreService.getTheatreById(id);

        if (!theatre.active()) {
            throw new com.seeshow.backend.exception.ResourceNotFoundException(
                    "Theatre not found with id: " + id);
        }

        return ResponseEntity.ok(theatre);

    }

        //Admin only
        @PutMapping("/{id}")
        @PreAuthorize("hasRole('ADMIN')")
        public ResponseEntity<TheatreResponse> updateTheatre(
                @PathVariable Long id,
                @Valid @RequestBody TheatreRequest request) {

            return ResponseEntity.ok(
                    theatreService.updateTheatre(id, request));
        }

        // Admin: Deactivate a theatre
        @PatchMapping("/{id}/deactivate")
        @PreAuthorize("hasRole('ADMIN')")
        public ResponseEntity<Void> deactivateTheatre(
                @PathVariable Long id) {

            theatreService.deactivateTheatre(id);

            return ResponseEntity.noContent().build();
    }
}
