package com.zuna.springboot_jwt_security.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.zuna.springboot_jwt_security.model.User;
import java.util.Optional;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}

