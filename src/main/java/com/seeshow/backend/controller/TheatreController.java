package com.seeshow.backend.controller;


import com.seeshow.backend.dto.theatre.TheatreRequest;
import com.seeshow.backend.dto.theatre.TheatreResponse;
import com.seeshow.backend.service.TheatreService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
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
    public ResponseEntity<Page<TheatreResponse>> getAllTheatres(
            @RequestParam(required = false) String city,

            @PageableDefault(
                    size = 10,
                    sort = "id",
                    direction = Sort.Direction.DESC
            ) Pageable pageable
    )
    {


        return ResponseEntity.ok(theatreService.getAllTheatres(city,pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TheatreResponse> getTheatreById(
            @PathVariable Long id) {

        return ResponseEntity.ok(theatreService.getTheatreById(id));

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
