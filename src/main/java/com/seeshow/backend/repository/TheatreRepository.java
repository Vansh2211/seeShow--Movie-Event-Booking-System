package com.seeshow.backend.repository;

import com.seeshow.backend.entity.Theatre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TheatreRepository extends JpaRepository<Theatre, Long> {

    List<Theatre> findAllByActiveTrue();
    Optional<Theatre> findByIdAndActiveTrue(Long id);
}
