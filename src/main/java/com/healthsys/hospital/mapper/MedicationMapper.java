package com.healthsys.hospital.mapper;

import com.healthsys.hospital.domain.Medication;
import com.healthsys.hospital.dto.MedicationDto;

import org.mapstruct.*;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface MedicationMapper {

  MedicationDto toDto(Medication entity);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  Medication toEntity(MedicationDto dto);
}
