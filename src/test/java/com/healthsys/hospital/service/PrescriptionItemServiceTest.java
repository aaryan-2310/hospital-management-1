package com.healthsys.hospital.service;

import com.healthsys.hospital.domain.PrescriptionItem;
import com.healthsys.hospital.dto.PrescriptionItemDto;
import com.healthsys.hospital.mapper.PrescriptionItemMapper;
import com.healthsys.hospital.repository.PrescriptionItemRepository;
import com.healthsys.hospital.service.PrescriptionItemService;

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
class PrescriptionItemServiceTest {

  @Mock private PrescriptionItemRepository repository;
  @Mock private PrescriptionItemMapper mapper;
  @InjectMocks private PrescriptionItemService service;

  @Test
  void findAll_returnsMappedDtos() {
    var entity = new PrescriptionItem();
    var dto = new PrescriptionItemDto();
    when(repository.findAll(any(Pageable.class)))
        .thenReturn(new PageImpl<>(java.util.List.of(entity)));
    when(mapper.toDto(entity)).thenReturn(dto);

    assertThat(service.findAll(PageRequest.of(0, 20)).getContent()).containsExactly(dto);
  }
}
