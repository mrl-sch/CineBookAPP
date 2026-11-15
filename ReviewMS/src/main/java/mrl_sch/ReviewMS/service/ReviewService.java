package mrl_sch.ReviewMS.service;

import mrl_sch.ReviewMS.dto.ReviewRequest;
import mrl_sch.ReviewMS.model.Review;
import mrl_sch.ReviewMS.repository.ReviewRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;

    public ReviewService(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    public List<Review> getReviewByMovie(Long movieId){
        return reviewRepository.findByMovieIdOrderByCreatedAtDesc(movieId);
    }

    public Review addReview(ReviewRequest request){
        // Only one review by film
        if (reviewRepository.existsByMovieIdAndUserId(request.getMovieId(), request.getUserId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Vous avez déjà donné votre avis sur ce film");
        }
        Review review = new Review(
                null,
                request.getMovieId(),
                request.getUserId(),
                request.getUserName(),
                request.getRating(),
                request.getComment(),
                LocalDateTime.now());

        return reviewRepository.save(review);
    }
}
