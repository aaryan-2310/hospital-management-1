package com.healthsys.hospital.dto;


import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentDto {

  private Long id;
  private Boolean active;
  private Integer capacity;
  private String code;
  private Integer floor;
  private String name;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
