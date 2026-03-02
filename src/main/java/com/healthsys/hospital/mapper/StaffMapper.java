package com.healthsys.hospital.mapper;

import com.healthsys.hospital.domain.Staff;
import com.healthsys.hospital.dto.StaffDto;

import org.mapstruct.*;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface StaffMapper {

  StaffDto toDto(Staff entity);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  Staff toEntity(StaffDto dto);
}
