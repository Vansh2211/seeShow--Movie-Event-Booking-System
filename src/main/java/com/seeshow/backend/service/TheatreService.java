package com.seeshow.backend.service;

import com.seeshow.backend.dto.theatre.TheatreRequest;
import com.seeshow.backend.dto.theatre.TheatreResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface TheatreService {

    TheatreResponse createTheatre(TheatreRequest request);

    Page<TheatreResponse> getAllTheatres(String city, Pageable pageable);

    TheatreResponse getTheatreById(Long id);

    TheatreResponse updateTheatre(Long id, TheatreRequest request);

    void deactivateTheatre(Long id);
}
