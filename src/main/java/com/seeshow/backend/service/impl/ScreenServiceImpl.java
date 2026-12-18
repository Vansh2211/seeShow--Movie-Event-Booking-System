package com.seeshow.backend.service.impl;

import com.seeshow.backend.dto.screen.ScreenRequest;
import com.seeshow.backend.dto.screen.ScreenResponse;
import com.seeshow.backend.entity.Screen;
import com.seeshow.backend.entity.Theatre;
import com.seeshow.backend.exception.ResourceNotFoundException;
import com.seeshow.backend.repository.ScreenRepository;
import com.seeshow.backend.repository.TheatreRepository;
import com.seeshow.backend.service.ScreenService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ScreenServiceImpl implements ScreenService {

    private final ScreenRepository screenRepository;
    private final TheatreRepository theatreRepository;

    @Override
    @Transactional
    public ScreenResponse createScreen(ScreenRequest request){

        Theatre theatre = getActiveTheatre(request.theatreId());

        Screen screen = new Screen();
        mapRequestToEntity(request,screen);
        screen.setTheatre(theatre);

        Screen savedScreen = screenRepository.save(screen);

        return mapToResponse(savedScreen);
    }

    @Override
    public Page<ScreenResponse> getAllScreens(
            Long theatreId,
            Pageable pageable) {

        Page<Screen> screens;

        if (theatreId != null) {
            screens = screenRepository
                    .findAllByActiveTrueAndTheatreId(theatreId, pageable);
        } else {
            screens = screenRepository.findAllByActiveTrue(pageable);
        }

        return screens.map(this::mapToResponse);
    }

    @Override
    public ScreenResponse getScreenById(Long id) {

        Screen screen = screenRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Active screen not found with id: " + id
                        )
                );

        return mapToResponse(screen);
    }

    @Override
    @Transactional
    public ScreenResponse updateScreen(Long id, ScreenRequest request) {

        Screen screen = screenRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Active screen not found with id: " + id
                        )
                );

        Theatre theatre = getActiveTheatre(request.theatreId());

        mapRequestToEntity(request, screen);
        screen.setTheatre(theatre);

        Screen updatedScreen = screenRepository.save(screen);

        return mapToResponse(updatedScreen);
    }

    @Override
    @Transactional
    public void deactivateScreen(Long id) {

        Screen screen = screenRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Active screen not found with id: " + id
                        )
                );

        screen.setActive(false);
        screenRepository.save(screen);
    }

    private Theatre getActiveTheatre(Long theatreId) {

        return theatreRepository.findByIdAndActiveTrue(theatreId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Active theatre not found with id: " + theatreId
                        )
                );
    }

    private void mapRequestToEntity(
            ScreenRequest request,
            Screen screen) {

        screen.setName(request.name());
        screen.setTotalSeats(request.totalSeats());
        screen.setScreenType(request.screenType());
    }

    private ScreenResponse mapToResponse(Screen screen) {

        return new ScreenResponse(
                screen.getId(),
                screen.getName(),
                screen.getTotalSeats(),
                screen.getScreenType(),
                screen.getActive(),
                screen.getTheatre().getId(),
                screen.getTheatre().getName(),
                screen.getCreatedAt()
        );
    }

}
