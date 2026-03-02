package com.healthsys.hospital.dto;

import com.healthsys.hospital.domain.MedicationUnit;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MedicationDto {

  private Long id;
  private Boolean active;
  private String category;
  private String genericName;
  private String name;
  private Integer reorderLevel;
  private Integer stockLevel;
  private MedicationUnit unit;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
