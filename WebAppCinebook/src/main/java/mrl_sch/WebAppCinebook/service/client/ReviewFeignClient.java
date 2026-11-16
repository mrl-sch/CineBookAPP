package mrl_sch.WebAppCinebook.service.client;

import mrl_sch.WebAppCinebook.dto.ReviewDTO;
import mrl_sch.WebAppCinebook.dto.ReviewRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "ReviewMS")
public interface ReviewFeignClient {

    @GetMapping("/api/reviews")
    List<ReviewDTO> getReviewByMovie(@RequestParam("movieId") Long movieId);

    @PostMapping("/api/reviews")
    ReviewDTO addReview(@RequestBody ReviewRequest request);
}
