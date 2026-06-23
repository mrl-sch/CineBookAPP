package mrl_sch.AuthMS.repository;

import mrl_sch.AuthMS.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
