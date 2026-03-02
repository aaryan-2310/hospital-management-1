package com.healthsys.hospital.mapper;

import com.healthsys.hospital.domain.Appointment;
import com.healthsys.hospital.dto.AppointmentDto;

import org.mapstruct.*;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface AppointmentMapper {

  AppointmentDto toDto(Appointment entity);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  Appointment toEntity(AppointmentDto dto);
}
