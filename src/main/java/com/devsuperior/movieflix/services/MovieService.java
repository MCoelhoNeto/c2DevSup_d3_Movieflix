package com.devsuperior.movieflix.services;

import com.devsuperior.movieflix.dto.MovieCardDTO;
import com.devsuperior.movieflix.repositories.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MovieService {

    @Autowired
    MovieRepository movieRepository;


    @Transactional(readOnly = true)
    public Page<MovieCardDTO> findAllPaged(Long genreId, Pageable pageable) {
        Long effectiveGenreId = (genreId == null || genreId == 0) ? null : genreId;
        return movieRepository.findMoviesByGenre(effectiveGenreId, pageable);
    }
}
