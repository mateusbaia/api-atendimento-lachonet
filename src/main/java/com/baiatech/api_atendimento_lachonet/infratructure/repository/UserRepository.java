package com.baiatech.api_atendimento_lachonet.infratructure.repository;

import com.baiatech.api_atendimento_lachonet.infratructure.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    @Transactional
    void deleteByEmail(String email);
}
