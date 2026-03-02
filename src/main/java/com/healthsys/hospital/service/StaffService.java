package com.healthsys.hospital.service;

import com.healthsys.hospital.domain.Staff;
import com.healthsys.hospital.dto.StaffDto;
import com.healthsys.hospital.mapper.StaffMapper;
import com.healthsys.hospital.repository.StaffRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class StaffService {

  private final StaffRepository repository;
  private final StaffMapper mapper;

  // <SPEC_FORGE:SERVICE:Staff:GENERATED:V1:START>
  public Page<StaffDto> findAll(Pageable pageable) {
    
    return repository.findAllByDeletedFalse(pageable).map(mapper::toDto);
  }

  public Optional<StaffDto> findById(Long id) {
    return repository.findByIdAndDeletedFalse(id).map(mapper::toDto);
  }

  @Transactional
  public StaffDto create(StaffDto dto) {
    return mapper.toDto(repository.save(mapper.toEntity(dto)));
  }

  @Transactional
  public Optional<StaffDto> update(Long id, StaffDto dto) {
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
  // <SPEC_FORGE:SERVICE:Staff:GENERATED:V1:END>
}
