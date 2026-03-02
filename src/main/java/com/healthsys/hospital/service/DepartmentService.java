package com.healthsys.hospital.service;

import com.healthsys.hospital.domain.Department;
import com.healthsys.hospital.dto.DepartmentDto;
import com.healthsys.hospital.mapper.DepartmentMapper;
import com.healthsys.hospital.repository.DepartmentRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DepartmentService {

  private final DepartmentRepository repository;
  private final DepartmentMapper mapper;

  // <SPEC_FORGE:SERVICE:Department:GENERATED:V1:START>
  public Page<DepartmentDto> findAll(Pageable pageable) {
    return repository.findAll(pageable).map(mapper::toDto);
    
  }

  public Optional<DepartmentDto> findById(Long id) {
    return repository.findById(id).map(mapper::toDto);
  }

  @Transactional
  public DepartmentDto create(DepartmentDto dto) {
    return mapper.toDto(repository.save(mapper.toEntity(dto)));
  }

  @Transactional
  public Optional<DepartmentDto> update(Long id, DepartmentDto dto) {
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
  // <SPEC_FORGE:SERVICE:Department:GENERATED:V1:END>
}
