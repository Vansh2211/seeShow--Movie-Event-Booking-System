package com.seeshow.backend.repository;

import com.seeshow.backend.entity.Theatre;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TheatreRepository extends JpaRepository<Theatre, Long> {

    Page<Theatre> findAllByActiveTrue(Pageable pageable);

    Page<Theatre> findAllByActiveTrueAndCityIgnoreCase(
            String city,
            Pageable pageable
    );

    Optional<Theatre> findByIdAndActiveTrue(Long id);

}
