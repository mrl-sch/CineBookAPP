package mrl_sch.AuthMS.repository;

import mrl_sch.AuthMS.model.Seat;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SeatRepository extends JpaRepository<Seat, Long> {
}
