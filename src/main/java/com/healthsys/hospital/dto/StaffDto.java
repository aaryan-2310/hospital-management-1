package com.healthsys.hospital.dto;

import com.healthsys.hospital.domain.StaffRole;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StaffDto {

  private Long id;
  private Boolean active;
  private String email;
  private String employeeId;
  private String firstName;
  private String lastName;
  private String licenseNumber;
  private String phone;
  private StaffRole role;
  private String specialisation;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
