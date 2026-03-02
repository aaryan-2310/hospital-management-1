package com.healthsys.hospital.service;

import com.healthsys.hospital.domain.Patient;
import com.healthsys.hospital.dto.PatientDto;
import com.healthsys.hospital.mapper.PatientMapper;
import com.healthsys.hospital.repository.PatientRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PatientService {

  private final PatientRepository repository;
  private final PatientMapper mapper;

  // <SPEC_FORGE:SERVICE:Patient:GENERATED:V1:START>
  public Page<PatientDto> findAll(Pageable pageable) {
    
    return repository.findAllByDeletedFalse(pageable).map(mapper::toDto);
  }

  public Optional<PatientDto> findById(Long id) {
    return repository.findByIdAndDeletedFalse(id).map(mapper::toDto);
  }

  @Transactional
  public PatientDto create(PatientDto dto) {
    return mapper.toDto(repository.save(mapper.toEntity(dto)));
  }

  @Transactional
  public Optional<PatientDto> update(Long id, PatientDto dto) {
    return repository.findById(id)
        .map(existing -> {
          mapper.toDto(existing); // merge fields here
          return mapper.toDto(repository.save(existing));
        });
  }

  @Transactional
  public boolean delete(Long id) {
    if (!repository.existsById(id)) return false;
    repository.findById(id).ifPresent(e -> { e.setDeleted(true); repository.save(e); });
    return true;
  }
  // <SPEC_FORGE:SERVICE:Patient:GENERATED:V1:END>
}
