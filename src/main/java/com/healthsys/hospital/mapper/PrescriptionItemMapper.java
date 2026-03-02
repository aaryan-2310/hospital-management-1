package com.healthsys.hospital.mapper;

import com.healthsys.hospital.domain.PrescriptionItem;
import com.healthsys.hospital.dto.PrescriptionItemDto;

import org.mapstruct.*;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface PrescriptionItemMapper {

  PrescriptionItemDto toDto(PrescriptionItem entity);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  PrescriptionItem toEntity(PrescriptionItemDto dto);
}
