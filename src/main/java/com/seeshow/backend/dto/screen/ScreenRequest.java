package com.seeshow.backend.dto.screen;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ScreenRequest (

    @NotBlank
    @Size(max = 100)
    String name,

    @NotNull
    @Min(1)
    Integer totalSeats,

    @NotBlank
    @Size(max = 50)
    String screenType,

    @NotNull
    @Min(1)
    Long theatreId
) {

}
