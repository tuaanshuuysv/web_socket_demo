package com.example.wssupportchat.repo;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.wssupportchat.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
