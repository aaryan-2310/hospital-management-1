package com.healthsys.hospital.service;

import com.healthsys.hospital.domain.Medication;
import com.healthsys.hospital.dto.MedicationDto;
import com.healthsys.hospital.mapper.MedicationMapper;
import com.healthsys.hospital.repository.MedicationRepository;
import com.healthsys.hospital.service.MedicationService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MedicationServiceTest {

  @Mock private MedicationRepository repository;
  @Mock private MedicationMapper mapper;
  @InjectMocks private MedicationService service;

  @Test
  void findAll_returnsMappedDtos() {
    var entity = new Medication();
    var dto = new MedicationDto();
    when(repository.findAll(any(Pageable.class)))
        .thenReturn(new PageImpl<>(java.util.List.of(entity)));
    when(mapper.toDto(entity)).thenReturn(dto);

    assertThat(service.findAll(PageRequest.of(0, 20)).getContent()).containsExactly(dto);
  }
}
