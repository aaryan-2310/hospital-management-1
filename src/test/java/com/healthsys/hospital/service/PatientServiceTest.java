package com.healthsys.hospital.service;

import com.healthsys.hospital.domain.Patient;
import com.healthsys.hospital.dto.PatientDto;
import com.healthsys.hospital.mapper.PatientMapper;
import com.healthsys.hospital.repository.PatientRepository;
import com.healthsys.hospital.service.PatientService;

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
class PatientServiceTest {

  @Mock private PatientRepository repository;
  @Mock private PatientMapper mapper;
  @InjectMocks private PatientService service;

  @Test
  void findAll_returnsMappedDtos() {
    var entity = new Patient();
    var dto = new PatientDto();
    when(repository.findAllByDeletedFalse(any(Pageable.class)))
        .thenReturn(new PageImpl<>(java.util.List.of(entity)));
    when(mapper.toDto(entity)).thenReturn(dto);

    assertThat(service.findAll(PageRequest.of(0, 20)).getContent()).containsExactly(dto);
  }
}
