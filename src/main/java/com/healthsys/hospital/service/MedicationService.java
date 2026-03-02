package com.healthsys.hospital.service;

import com.healthsys.hospital.domain.Medication;
import com.healthsys.hospital.dto.MedicationDto;
import com.healthsys.hospital.mapper.MedicationMapper;
import com.healthsys.hospital.repository.MedicationRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MedicationService {

  private final MedicationRepository repository;
  private final MedicationMapper mapper;

  // <SPEC_FORGE:SERVICE:Medication:GENERATED:V1:START>
  public Page<MedicationDto> findAll(Pageable pageable) {
    return repository.findAll(pageable).map(mapper::toDto);
    
  }

  public Optional<MedicationDto> findById(Long id) {
    return repository.findById(id).map(mapper::toDto);
  }

  @Transactional
  public MedicationDto create(MedicationDto dto) {
    return mapper.toDto(repository.save(mapper.toEntity(dto)));
  }

  @Transactional
  public Optional<MedicationDto> update(Long id, MedicationDto dto) {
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
  // <SPEC_FORGE:SERVICE:Medication:GENERATED:V1:END>
}
