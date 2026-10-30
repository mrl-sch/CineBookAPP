package mrl_sch.AuthMS.repository;

import mrl_sch.AuthMS.model.Prog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProgRepository extends JpaRepository<Prog, Long> {
    List<Prog> findByMovieIdOrderByStartTime(Long movieId);
}
