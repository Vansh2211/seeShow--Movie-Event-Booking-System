package com.seeshow.backend.repository;

import com.seeshow.backend.entity.Screen;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ScreenRepository extends JpaRepository<Screen, Long> {

    Page<Screen> findAllByActiveTrue(Pageable pageable);

    Page<Screen> findAllByActiveTrueAndTheatreId(
            Long theatreId,
            Pageable pageable
    );

    Optional<Screen> findByIdAndActiveTrue(Long id);
}
