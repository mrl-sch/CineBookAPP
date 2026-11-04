package mrl_sch.WebAppCinebook.service;

import mrl_sch.WebAppCinebook.dto.BookingRequest;
import mrl_sch.WebAppCinebook.dto.ProgAvailabilityDTO;
import mrl_sch.WebAppCinebook.dto.ReservationDTO;
import mrl_sch.WebAppCinebook.model.User;
import mrl_sch.WebAppCinebook.service.client.CinebookFeignClient;
import mrl_sch.WebAppCinebook.service.client.ReservationFeignClient;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservationService {

    private final ReservationFeignClient reservationFeignClient;
    private final CinebookFeignClient cinebookFeignClient;

    public ReservationService(ReservationFeignClient reservationFeignClient, CinebookFeignClient cinebookFeignClient) {
        this.reservationFeignClient = reservationFeignClient;
        this.cinebookFeignClient = cinebookFeignClient;
    }

    private Long getUserId(String email){
        User user = cinebookFeignClient.findUserByEmail(email).getBody();
        return user.getId();
    }

    public ProgAvailabilityDTO getAvailability(Long progId){
        return reservationFeignClient.getAvailability(progId);
    }

    public void reserve(String email, Long progId, Integer nbPlaces) {
        reservationFeignClient.reserve(new BookingRequest(getUserId(email), progId, nbPlaces));
    }

    public List<ReservationDTO> getMyReservations(String email){
        return reservationFeignClient.getUserReservations(getUserId(email));
    }

    public void cancel(String email, Long reservationId) {
        reservationFeignClient.cancel(reservationId, getUserId(email));
    }
}
