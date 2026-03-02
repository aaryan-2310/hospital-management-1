package com.healthsys.hospital.repository;

import com.healthsys.hospital.domain.Patient;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
  Page<Patient> findAllByDeletedFalse(Pageable pageable);
  Optional<Patient> findByIdAndDeletedFalse(Long id);
}
