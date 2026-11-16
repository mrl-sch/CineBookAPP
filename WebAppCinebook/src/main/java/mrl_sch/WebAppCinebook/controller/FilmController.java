package mrl_sch.WebAppCinebook.controller;

import feign.FeignException;
import mrl_sch.WebAppCinebook.dto.ReviewDTO;
import mrl_sch.WebAppCinebook.service.CatalogService;
import mrl_sch.WebAppCinebook.service.ReviewService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class FilmController {

    private final CatalogService catalogService;
    private final ReviewService reviewService;

    public FilmController(CatalogService catalogService, ReviewService reviewService) {
        this.catalogService = catalogService;
        this.reviewService = reviewService;
    }

    @GetMapping({"/", "/accueil"})
    public String accueil(Model model) {
        model.addAttribute("movies", catalogService.getAllMovies());
        return "WEB/user/accueil";
    }

    @GetMapping("/film")
    public String films(Model model) {
        model.addAttribute("movies", catalogService.getAllMovies());
        model.addAttribute("progsByMovie", catalogService.getProgsByMovieId());
        return "WEB/user/film";
    }

    @GetMapping("/film/{id}")
    public String filmDetails(@PathVariable("id") Long id, @AuthenticationPrincipal UserDetails userDetails, Model model) {
        model.addAttribute("movie", catalogService.getMovieById(id));
        model.addAttribute("progs", catalogService.getProgsByMovie(id));

        List<ReviewDTO> reviews = reviewService.getReviews(id);
        model.addAttribute("reviews", reviews);
        model.addAttribute("averageRating", reviewService.getAverageRating(reviews));
        model.addAttribute("connected", userDetails != null);
        return "WEB/user/film-detail";
    }

    @PostMapping("/film/{id}/avis")
    public String addReview(@PathVariable("id") Long id,
                            @RequestParam("rating") Integer rating,
                            @RequestParam(value = "comment", required = false) String comment,
                            @AuthenticationPrincipal UserDetails userDetails,
                            RedirectAttributes redirectAttributes) {
        try {
            reviewService.addReview(userDetails.getUsername(), id, rating, comment);
            redirectAttributes.addFlashAttribute("success", "Merci pour votre avis !");
        } catch (FeignException.Conflict e) {
            redirectAttributes.addFlashAttribute("error", "Vous avez déjà donné votre avis sur ce film");
        } catch (FeignException.BadRequest e) {
            redirectAttributes.addFlashAttribute("error", "Avis invalide : note de 1 à 5, 500 caractères maximum");
        } catch (FeignException e) {
            redirectAttributes.addFlashAttribute("error", "Le service des avis est indisponible, réessayez plus tard");
        }
        return "redirect:/film/" + id;
    }

    @GetMapping("/cinemas")
    public String cinemas() {
        return "WEB/user/cinemas";
    }
}
