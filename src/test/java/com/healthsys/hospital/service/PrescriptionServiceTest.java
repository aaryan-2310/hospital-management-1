package com.healthsys.hospital.service;

import com.healthsys.hospital.domain.Prescription;
import com.healthsys.hospital.dto.PrescriptionDto;
import com.healthsys.hospital.mapper.PrescriptionMapper;
import com.healthsys.hospital.repository.PrescriptionRepository;
import com.healthsys.hospital.service.PrescriptionService;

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
class PrescriptionServiceTest {

  @Mock private PrescriptionRepository repository;
  @Mock private PrescriptionMapper mapper;
  @InjectMocks private PrescriptionService service;

  @Test
  void findAll_returnsMappedDtos() {
    var entity = new Prescription();
    var dto = new PrescriptionDto();
    when(repository.findAll(any(Pageable.class)))
        .thenReturn(new PageImpl<>(java.util.List.of(entity)));
    when(mapper.toDto(entity)).thenReturn(dto);

    assertThat(service.findAll(PageRequest.of(0, 20)).getContent()).containsExactly(dto);
  }
}
