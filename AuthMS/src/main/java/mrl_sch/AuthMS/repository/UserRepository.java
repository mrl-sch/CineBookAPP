package mrl_sch.AuthMS.repository;

import mrl_sch.AuthMS.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail (String email);
    boolean existsByEmail(String email);
}
