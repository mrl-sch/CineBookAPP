package mrl_sch.AuthMS.repository;

import mrl_sch.AuthMS.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
}
