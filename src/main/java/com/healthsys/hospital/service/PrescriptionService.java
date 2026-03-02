package com.healthsys.hospital.service;

import com.healthsys.hospital.domain.Prescription;
import com.healthsys.hospital.dto.PrescriptionDto;
import com.healthsys.hospital.mapper.PrescriptionMapper;
import com.healthsys.hospital.repository.PrescriptionRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PrescriptionService {

  private final PrescriptionRepository repository;
  private final PrescriptionMapper mapper;

  // <SPEC_FORGE:SERVICE:Prescription:GENERATED:V1:START>
  public Page<PrescriptionDto> findAll(Pageable pageable) {
    return repository.findAll(pageable).map(mapper::toDto);
    
  }

  public Optional<PrescriptionDto> findById(Long id) {
    return repository.findById(id).map(mapper::toDto);
  }

  @Transactional
  public PrescriptionDto create(PrescriptionDto dto) {
    return mapper.toDto(repository.save(mapper.toEntity(dto)));
  }

  @Transactional
  public Optional<PrescriptionDto> update(Long id, PrescriptionDto dto) {
    return repository.findById(id)
        .map(existing -> {
          mapper.toDto(existing); // merge fields here
          return mapper.toDto(repository.save(existing));
        });
  }

  @Transactional
  public boolean delete(Long id) {
    if (!repository.existsById(id)) return false;
    repository.deleteById(id);
    return true;
  }
  // <SPEC_FORGE:SERVICE:Prescription:GENERATED:V1:END>
}
