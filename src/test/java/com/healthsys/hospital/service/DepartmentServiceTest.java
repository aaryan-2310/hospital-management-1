package com.healthsys.hospital.service;

import com.healthsys.hospital.domain.Department;
import com.healthsys.hospital.dto.DepartmentDto;
import com.healthsys.hospital.mapper.DepartmentMapper;
import com.healthsys.hospital.repository.DepartmentRepository;
import com.healthsys.hospital.service.DepartmentService;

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
class DepartmentServiceTest {

  @Mock private DepartmentRepository repository;
  @Mock private DepartmentMapper mapper;
  @InjectMocks private DepartmentService service;

  @Test
  void findAll_returnsMappedDtos() {
    var entity = new Department();
    var dto = new DepartmentDto();
    when(repository.findAll(any(Pageable.class)))
        .thenReturn(new PageImpl<>(java.util.List.of(entity)));
    when(mapper.toDto(entity)).thenReturn(dto);

    assertThat(service.findAll(PageRequest.of(0, 20)).getContent()).containsExactly(dto);
  }
}
