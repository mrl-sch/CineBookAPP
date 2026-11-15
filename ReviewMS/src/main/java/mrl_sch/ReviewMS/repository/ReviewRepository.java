package mrl_sch.ReviewMS.repository;

import mrl_sch.ReviewMS.model.Review;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ReviewRepository extends MongoRepository<Review, String> {

    List<Review> findByMovieIdOrderByCreatedAtDesc(Long movieId);

    boolean existsByMovieIdAndUserId(Long movieId, Long userId);

}
