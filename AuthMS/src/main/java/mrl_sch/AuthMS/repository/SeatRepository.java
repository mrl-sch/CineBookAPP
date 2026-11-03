package mrl_sch.AuthMS.repository;

import mrl_sch.AuthMS.model.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SeatRepository extends JpaRepository<Seat, Long> {
    List<Seat> findByRoomIdOrderByRowLetterAscSeatNumberAsc(Long roomId);
}
