package com.govind.lostfoundportal.repository;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.govind.lostfoundportal.entity.User;
public interface UserRepository extends JpaRepository<User, Long> {
        Optional<User> findByEmail(String email);
}
