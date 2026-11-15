package mrl_sch.WebAppCinebook.controller;

import feign.FeignException;
import mrl_sch.WebAppCinebook.dto.ReservationDTO;
import mrl_sch.WebAppCinebook.service.ReservationService;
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
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping("/reserver")
    public String reserver(@RequestParam("progId") Long progId, Model model) {
        model.addAttribute("availability", reservationService.getAvailability(progId));
        return "WEB/user/reserver";
    }

    @PostMapping("/reserver")
    public String reserve(@RequestParam("progId") Long progId,
                          @RequestParam("nbPlaces") Integer nbPlaces,
                          @AuthenticationPrincipal UserDetails userDetails,
                          RedirectAttributes redirectAttributes) {
        try {
            reservationService.reserve(userDetails.getUsername(), progId, nbPlaces);
        } catch (FeignException e) {
            redirectAttributes.addFlashAttribute("error", e.contentUTF8());
            return "redirect:/reserver?progId=" + progId;
        }
        redirectAttributes.addFlashAttribute("success", "Réservation confirmée");
        return "redirect:/reservations";
    }

    @GetMapping("/reservations")
    public String reservations(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        List<ReservationDTO> reservations = reservationService.getMyReservations(userDetails.getUsername());
        model.addAttribute("upcomingReservations", reservationService.filterUpcoming(reservations));
        model.addAttribute("pastReservations", reservationService.filterPast(reservations));
        return "WEB/user/reservations";
    }

    @PostMapping("/reservations/{id}/annuler")
    public String cancel(@PathVariable("id") Long id,
                         @AuthenticationPrincipal UserDetails userDetails,
                         RedirectAttributes redirectAttributes) {
        try {
            reservationService.cancel(userDetails.getUsername(), id);
            redirectAttributes.addFlashAttribute("success", "Réservation annulée");
        } catch (FeignException e) {
            redirectAttributes.addFlashAttribute("error", e.contentUTF8());
        }
        return "redirect:/reservations";
    }
}
