package mrl_sch.WebAppCinebook.service;

import feign.FeignException;
import mrl_sch.WebAppCinebook.dto.ReviewDTO;
import mrl_sch.WebAppCinebook.dto.ReviewRequest;
import mrl_sch.WebAppCinebook.model.User;
import mrl_sch.WebAppCinebook.service.client.CinebookFeignClient;
import mrl_sch.WebAppCinebook.service.client.ReviewFeignClient;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {

    private final ReviewFeignClient reviewFeignClient;
    private final CinebookFeignClient cinebookFeignClient;

    public ReviewService(ReviewFeignClient reviewFeignClient, CinebookFeignClient cinebookFeignClient) {
        this.reviewFeignClient = reviewFeignClient;
        this.cinebookFeignClient = cinebookFeignClient;
    }

    public List<ReviewDTO> getReviews(Long movieId) {
        try {
            return reviewFeignClient.getReviewByMovie(movieId);
        } catch (FeignException e) {
            return List.of();
        }
    }

    public Double getAverageRating(List<ReviewDTO> reviews) {
        if (reviews.isEmpty()) {
            return null;
        }
        int total = 0;
        for (ReviewDTO review : reviews) {
            total += review.getRating();
        }
        return (double) total / reviews.size();
    }

    public void addReview(String email, Long movieId, Integer rating, String comment) {
        // Session User
        User user = cinebookFeignClient.findUserByEmail(email).getBody();
        ReviewRequest request = new ReviewRequest(movieId, user.getId(), user.getName(), rating, comment);
        reviewFeignClient.addReview(request);
    }
}
