package com.seeshow.backend.dto.screen;

import java.time.LocalDateTime;

public record ScreenResponse(
        Long id,
        String name,
        Integer totalSeats,
        String screenType,
        Boolean active,
        Long theatreId,
        String theatreName,
        LocalDateTime createdAt
) {
}
