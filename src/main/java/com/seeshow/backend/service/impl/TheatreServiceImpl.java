package com.seeshow.backend.service.impl;

import com.seeshow.backend.dto.theatre.TheatreRequest;
import com.seeshow.backend.dto.theatre.TheatreResponse;
import com.seeshow.backend.entity.Theatre;
import com.seeshow.backend.exception.ResourceNotFoundException;
import com.seeshow.backend.repository.TheatreRepository;
import com.seeshow.backend.service.TheatreService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TheatreServiceImpl implements TheatreService {

    private final TheatreRepository theatreRepository;

    @Override
    @Transactional
    public TheatreResponse createTheatre(TheatreRequest request){

        Theatre theatre = new Theatre();
        mapRequestToEntity(request,theatre);

        Theatre savedTheatre = theatreRepository.save(theatre);

        return mapToResponse(theatre);
    }

    @Override
    public Page<TheatreResponse> getAllTheatres(
            String city,
            Pageable pageable
    ){

        Page<Theatre> theatres;

        if (city != null && !city.isBlank()) {

            theatres = theatreRepository
                    .findAllByActiveTrueAndCityIgnoreCase(
                            city.trim(),
                            pageable
                    );

        } else {

            theatres = theatreRepository
                    .findAllByActiveTrue(pageable);
        }

        return theatres.map(this::mapToResponse);
    }

    @Override
    public TheatreResponse getTheatreById(Long id){
        Theatre theatre = theatreRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("Active theatre not found with id: " + id));

        return mapToResponse(theatre);
    }

    @Override
    @Transactional
    public TheatreResponse updateTheatre(Long id, TheatreRequest request) {

        Theatre theatre = theatreRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Theatre not found with id: " + id)
                );

        mapRequestToEntity(request, theatre);

        Theatre updatedTheatre = theatreRepository.save(theatre);

        return mapToResponse(updatedTheatre);
    }

    @Override
    @Transactional
    public void deactivateTheatre(Long id) {

        Theatre theatre = theatreRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Theatre not found with id: " + id)
                );

        theatre.setActive(false);

        theatreRepository.save(theatre);
    }

    private void mapRequestToEntity(TheatreRequest request, Theatre theatre) {

        theatre.setName(request.name());
        theatre.setAddress(request.address());
        theatre.setCity(request.city());
        theatre.setState(request.state());
        theatre.setPincode(request.pincode());
        theatre.setContactNumber(request.contactNumber());
    }

    private TheatreResponse mapToResponse(Theatre theatre) {

        return new TheatreResponse(
                theatre.getId(),
                theatre.getName(),
                theatre.getAddress(),
                theatre.getCity(),
                theatre.getState(),
                theatre.getPincode(),
                theatre.getContactNumber(),
                theatre.getActive(),
                theatre.getCreatedAt()
        );
    }

}
