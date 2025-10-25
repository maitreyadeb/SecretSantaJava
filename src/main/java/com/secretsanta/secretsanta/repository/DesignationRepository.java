package com.secretsanta.secretsanta.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.secretsanta.secretsanta.model.Designation;

@Repository
public interface DesignationRepository extends JpaRepository<Designation, Long> {

}
