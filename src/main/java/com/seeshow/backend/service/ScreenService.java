package com.seeshow.backend.service;

import com.seeshow.backend.dto.screen.ScreenRequest;
import com.seeshow.backend.dto.screen.ScreenResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ScreenService {

    ScreenResponse createScreen(ScreenRequest request);

    Page<ScreenResponse> getAllScreens(
            Long theatreId,
            Pageable pageable
    );

    ScreenResponse getScreenById(Long id);

    ScreenResponse updateScreen(Long id, ScreenRequest request);

    void deactivateScreen(Long id);

}
