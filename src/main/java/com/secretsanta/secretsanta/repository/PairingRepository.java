package com.secretsanta.secretsanta.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.secretsanta.secretsanta.model.Pairing;

@Repository
public interface PairingRepository extends JpaRepository<Pairing, Long> {
    Optional<Pairing> findBySantaUserId(Long santaUserId);
}
