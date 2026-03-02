package com.healthsys.hospital.service;

import com.healthsys.hospital.domain.Appointment;
import com.healthsys.hospital.dto.AppointmentDto;
import com.healthsys.hospital.mapper.AppointmentMapper;
import com.healthsys.hospital.repository.AppointmentRepository;
import com.healthsys.hospital.service.AppointmentService;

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
class AppointmentServiceTest {

  @Mock private AppointmentRepository repository;
  @Mock private AppointmentMapper mapper;
  @InjectMocks private AppointmentService service;

  @Test
  void findAll_returnsMappedDtos() {
    var entity = new Appointment();
    var dto = new AppointmentDto();
    when(repository.findAll(any(Pageable.class)))
        .thenReturn(new PageImpl<>(java.util.List.of(entity)));
    when(mapper.toDto(entity)).thenReturn(dto);

    assertThat(service.findAll(PageRequest.of(0, 20)).getContent()).containsExactly(dto);
  }
}
