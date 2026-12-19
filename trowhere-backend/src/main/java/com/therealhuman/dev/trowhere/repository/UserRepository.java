package com.therealhuman.dev.trowhere.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.therealhuman.dev.trowhere.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findUserById(Long id);

    User findUserByUsername(String username);

    User existsByUsername(String username);
}
