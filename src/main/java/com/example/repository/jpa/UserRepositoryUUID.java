package com.example.repository.jpa;


import com.example.entity.postgres.UUIDUser;
import com.example.entity.postgres.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepositoryUUID extends JpaRepository<UUIDUser, UUID> {

    Optional<User> findUserByEmail(String email);

    Boolean existsByEmail(String email);
}