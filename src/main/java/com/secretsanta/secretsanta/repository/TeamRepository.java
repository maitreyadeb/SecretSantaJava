package com.secretsanta.secretsanta.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.secretsanta.secretsanta.model.Team;

@Repository
public interface TeamRepository extends JpaRepository<Team, Long> {
    
}