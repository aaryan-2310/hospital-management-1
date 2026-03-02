package com.healthsys.hospital.dto;

import java.time.LocalDate;
import com.healthsys.hospital.domain.PatientBloodGroup;
import com.healthsys.hospital.domain.PatientGender;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatientDto {

  private Long id;
  private Boolean active;
  private String allergies;
  private PatientBloodGroup bloodGroup;
  private LocalDate dateOfBirth;
  private String email;
  private String firstName;
  private PatientGender gender;
  private String lastName;
  private String mrn;
  private String phone;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
