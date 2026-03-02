package com.healthsys.hospital.mapper;

import com.healthsys.hospital.domain.Patient;
import com.healthsys.hospital.dto.PatientDto;

import org.mapstruct.*;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface PatientMapper {

  PatientDto toDto(Patient entity);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  Patient toEntity(PatientDto dto);
}
