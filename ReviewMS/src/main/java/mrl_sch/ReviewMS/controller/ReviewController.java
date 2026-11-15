package mrl_sch.ReviewMS.controller;

import jakarta.validation.Valid;
import mrl_sch.ReviewMS.dto.ReviewRequest;
import mrl_sch.ReviewMS.model.Review;
import mrl_sch.ReviewMS.service.ReviewService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @GetMapping
    public List<Review> getReviewByMovie(@RequestParam("movieId") Long movieId) {
        return reviewService.getReviewByMovie(movieId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Review addReview(@Valid @RequestBody ReviewRequest request) {
        return reviewService.addReview(request);
    }
}
