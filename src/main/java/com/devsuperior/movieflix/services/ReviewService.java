package com.devsuperior.movieflix.services;

import com.devsuperior.movieflix.dto.ReviewDTO;
import com.devsuperior.movieflix.entities.Movie;
import com.devsuperior.movieflix.entities.Review;
import com.devsuperior.movieflix.entities.User;
import com.devsuperior.movieflix.repositories.MovieRepository;
import com.devsuperior.movieflix.repositories.ReviewRepository;
import com.devsuperior.movieflix.services.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private AuthService authService;

    @Transactional
    public ReviewDTO insert(ReviewDTO reviewDTO) {
        Review entityReview = new Review();
        copyDtoToEntity(reviewDTO, entityReview);
        entityReview = reviewRepository.save(entityReview);
        return new ReviewDTO(entityReview);
    }

    private void copyDtoToEntity(ReviewDTO reviewDTO, Review entityReview) {
        User user = authService.authenticated();

        Movie movie = movieRepository.findById(reviewDTO.getMovieId()).orElseThrow(() -> new ResourceNotFoundException("Movie not found"));

        entityReview.setId(reviewDTO.getId());
        entityReview.setText(reviewDTO.getText());
        entityReview.setMovie(movie);
        entityReview.setUser(user);
    }
}
