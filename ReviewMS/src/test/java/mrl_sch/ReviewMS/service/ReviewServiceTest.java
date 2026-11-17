package mrl_sch.ReviewMS.service;

import mrl_sch.ReviewMS.dto.ReviewRequest;
import mrl_sch.ReviewMS.model.Review;
import mrl_sch.ReviewMS.repository.ReviewRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires du service d'avis.
 * Le repository MongoDB est remplacé par un mock : aucune base n'est nécessaire.
 */
@ExtendWith(MockitoExtension.class)
class ReviewServiceTest {

    private static final Long MOVIE_ID = 12L;
    private static final Long USER_ID = 4L;

    @Mock
    private ReviewRepository reviewRepository;

    @InjectMocks
    private ReviewService reviewService;

    @Test
    void addReview_enregistreLAvisAvecSaDate() {
        when(reviewRepository.existsByMovieIdAndUserId(MOVIE_ID, USER_ID)).thenReturn(false);
        when(reviewRepository.save(any(Review.class))).thenAnswer(invocation -> invocation.getArgument(0));
        LocalDateTime avant = LocalDateTime.now();

        Review saved = reviewService.addReview(request());

        assertThat(saved.getMovieId()).isEqualTo(MOVIE_ID);
        assertThat(saved.getUserId()).isEqualTo(USER_ID);
        assertThat(saved.getUserName()).isEqualTo("Sacha");
        assertThat(saved.getRating()).isEqualTo(5);
        assertThat(saved.getComment()).isEqualTo("Tres bon film");
        assertThat(saved.getCreatedAt()).isBetween(avant, LocalDateTime.now());
    }

    @Test
    void addReview_refuseUnDeuxiemeAvisSurLeMemeFilm() {
        when(reviewRepository.existsByMovieIdAndUserId(MOVIE_ID, USER_ID)).thenReturn(true);

        assertThatThrownBy(() -> reviewService.addReview(request()))
                .isInstanceOfSatisfying(ResponseStatusException.class,
                        e -> assertThat(e.getStatusCode()).isEqualTo(HttpStatus.CONFLICT));

        verify(reviewRepository, never()).save(any(Review.class));
    }

    @Test
    void getReviewByMovie_renvoieLesAvisDuFilm() {
        List<Review> reviews = List.of(
                new Review("a2", MOVIE_ID, 7L, "Lea", 4, "Bien", LocalDateTime.now()),
                new Review("a1", MOVIE_ID, USER_ID, "Sacha", 5, "Top", LocalDateTime.now().minusDays(1)));
        when(reviewRepository.findByMovieIdOrderByCreatedAtDesc(MOVIE_ID)).thenReturn(reviews);

        assertThat(reviewService.getReviewByMovie(MOVIE_ID)).containsExactlyElementsOf(reviews);
    }

    private ReviewRequest request() {
        return new ReviewRequest(MOVIE_ID, USER_ID, "Sacha", 5, "Tres bon film");
    }
}
