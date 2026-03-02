package com.healthsys.hospital.mapper;

import com.healthsys.hospital.domain.Prescription;
import com.healthsys.hospital.dto.PrescriptionDto;

import org.mapstruct.*;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface PrescriptionMapper {

  PrescriptionDto toDto(Prescription entity);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  Prescription toEntity(PrescriptionDto dto);
}
