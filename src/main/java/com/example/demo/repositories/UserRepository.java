package com.example.demo.repositories;

import com.example.demo.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
  boolean existsByCelUsu(Integer celUsu);

  boolean existsByUsuUsu(String usuUsu);
}
