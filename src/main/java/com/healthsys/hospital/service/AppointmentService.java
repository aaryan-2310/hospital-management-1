package com.healthsys.hospital.service;

import com.healthsys.hospital.domain.Appointment;
import com.healthsys.hospital.dto.AppointmentDto;
import com.healthsys.hospital.mapper.AppointmentMapper;
import com.healthsys.hospital.repository.AppointmentRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AppointmentService {

  private final AppointmentRepository repository;
  private final AppointmentMapper mapper;

  // <SPEC_FORGE:SERVICE:Appointment:GENERATED:V1:START>
  public Page<AppointmentDto> findAll(Pageable pageable) {
    return repository.findAll(pageable).map(mapper::toDto);
    
  }

  public Optional<AppointmentDto> findById(Long id) {
    return repository.findById(id).map(mapper::toDto);
  }

  @Transactional
  public AppointmentDto create(AppointmentDto dto) {
    return mapper.toDto(repository.save(mapper.toEntity(dto)));
  }

  @Transactional
  public Optional<AppointmentDto> update(Long id, AppointmentDto dto) {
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
  // <SPEC_FORGE:SERVICE:Appointment:GENERATED:V1:END>
}
