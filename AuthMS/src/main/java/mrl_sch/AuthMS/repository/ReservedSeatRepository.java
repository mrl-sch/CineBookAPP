package mrl_sch.AuthMS.repository;

import mrl_sch.AuthMS.model.ReservedSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ReservedSeatRepository extends JpaRepository<ReservedSeat, Long> {
    @Query("select rs.seat.id from ReservedSeat rs where rs.prog.id = :progId")
    List<Long> findBookedSeatIdsByProgId(@Param("progId") Long progId);
}
