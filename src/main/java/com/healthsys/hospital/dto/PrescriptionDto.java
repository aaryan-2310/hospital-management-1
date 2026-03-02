package com.healthsys.hospital.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import com.healthsys.hospital.domain.PrescriptionStatus;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionDto {

  private Long id;
  private LocalDateTime issuedAt;
  private String notes;
  private String prescriptionNumber;
  private PrescriptionStatus status;
  private LocalDate validUntil;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
