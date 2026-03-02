package com.healthsys.hospital.service;

import com.healthsys.hospital.domain.PrescriptionItem;
import com.healthsys.hospital.dto.PrescriptionItemDto;
import com.healthsys.hospital.mapper.PrescriptionItemMapper;
import com.healthsys.hospital.repository.PrescriptionItemRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PrescriptionItemService {

  private final PrescriptionItemRepository repository;
  private final PrescriptionItemMapper mapper;

  // <SPEC_FORGE:SERVICE:PrescriptionItem:GENERATED:V1:START>
  public Page<PrescriptionItemDto> findAll(Pageable pageable) {
    return repository.findAll(pageable).map(mapper::toDto);
    
  }

  public Optional<PrescriptionItemDto> findById(Long id) {
    return repository.findById(id).map(mapper::toDto);
  }

  @Transactional
  public PrescriptionItemDto create(PrescriptionItemDto dto) {
    return mapper.toDto(repository.save(mapper.toEntity(dto)));
  }

  @Transactional
  public Optional<PrescriptionItemDto> update(Long id, PrescriptionItemDto dto) {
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
  // <SPEC_FORGE:SERVICE:PrescriptionItem:GENERATED:V1:END>
}
