package com.healthsys.hospital.repository;

import com.healthsys.hospital.domain.Staff;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Repository
public interface StaffRepository extends JpaRepository<Staff, Long> {
  Page<Staff> findAllByDeletedFalse(Pageable pageable);
  Optional<Staff> findByIdAndDeletedFalse(Long id);
}
