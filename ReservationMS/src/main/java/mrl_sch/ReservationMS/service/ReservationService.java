package mrl_sch.ReservationMS.service;

import feign.FeignException;
import mrl_sch.ReservationMS.client.AuthClient;
import mrl_sch.ReservationMS.dto.*;
import mrl_sch.ReservationMS.exception.ReservationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class ReservationService {

    private final AuthClient authClient;

    public ReservationService(AuthClient authClient) {
        this.authClient = authClient;
    }

    public static final int MAX_PLACES = 6;

    //TEST A REFAIRE

    //Find if Under 6 seat
    public ProgAvailabilityDTO getAvailabilty(Long progId){
        ProgDTO prog = authClient.getProgById(progId);
        List<Long> freeSeatIds = findFreeSeatId(prog);
        return new ProgAvailabilityDTO(prog, freeSeatIds.size());

    }

    public ReservationDTO reserve(BookingRequest request){
        Integer nbPlaces = request.nbPlaces();

        //Number of place in room
//        List<Long> chosenSeatIds = new ArrayList<>();
        if (nbPlaces == null || nbPlaces < 1 || nbPlaces > MAX_PLACES) {
            throw new ReservationException(HttpStatus.BAD_REQUEST,
                    "Entre 1 et " + MAX_PLACES + " places par réservation");
        }

        // 2. The prog aren't Start verificator
        ProgDTO prog = authClient.getProgById(request.progId());
        if (!prog.startTime().isAfter(LocalDateTime.now())) {
            throw new ReservationException(HttpStatus.BAD_REQUEST, "Cette séance a déjà commencé");
        }

        // 3 et 4. If seat are free ? We take the (X) first
        List<Long> freeSeatIds = findFreeSeatId(prog);
        if (freeSeatIds.size() < nbPlaces) {
            throw new ReservationException(HttpStatus.CONFLICT,
                    "Plus assez de places : " + freeSeatIds.size() + " restante(s)");
        }
        List<Long> chosenSeatIds = freeSeatIds.stream().limit(nbPlaces).toList();

        // 5. Save in Db : Unique contraint AuthMS protect multiple reservation
        try {
            return authClient.createReservation(
                    new ReservationRequest(request.userId(), prog.id(), chosenSeatIds));
        } catch (FeignException.Conflict e) {
            throw new ReservationException(HttpStatus.CONFLICT,
                    "Ces places viennent d'être réservées, réessayez");
        }
    }

    // To cancel only own Reservation and only before start
    public void cancel(Long reservationId, Long userId) {
        ReservationDTO reservation = authClient.getReservationById(reservationId);
        if (!reservation.user().id().equals(userId)) {
            throw new ReservationException(HttpStatus.FORBIDDEN, "Cette réservation ne vous appartient pas");
        }
        if (!reservation.prog().startTime().isAfter(LocalDateTime.now())) {
            throw new ReservationException(HttpStatus.BAD_REQUEST, "Séance passée : annulation impossible");
        }
        authClient.deleteReservation(reservationId);
    }

    public List<ReservationDTO> getUserReservations(Long userId) {
        return authClient.getReservationsByUser(userId);
    }

    private List<Long> findFreeSeatId(ProgDTO prog){
        // 1. GET id reserved for this prog
        List<Long> bookedSeatIds = authClient.getBookedSeatIds(prog.id());

        // 2. All seat for this room
        List<SeatDTO> roomSeats = authClient.getSeatsByRoom(prog.room().id());

        // 3. Keep seat are dont reserved
        List<Long> freeSeatIds = new ArrayList<>();
        for (SeatDTO seat : roomSeats) {
            if (!bookedSeatIds.contains(seat.id())) {
                freeSeatIds.add(seat.id());
            }
        }
        return freeSeatIds;
    }
}
