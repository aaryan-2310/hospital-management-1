package com.healthsys.hospital.dto;


import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionItemDto {

  private Long id;
  private String dosage;
  private Integer durationDays;
  private String frequency;
  private String instructions;
  private Integer quantity;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
