package com.healthsys.hospital.dto;

import java.time.LocalDateTime;
import com.healthsys.hospital.domain.AppointmentStatus;
import com.healthsys.hospital.domain.AppointmentType;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentDto {

  private Long id;
  private String cancelReason;
  private String diagnosis;
  private Integer durationMins;
  private String notes;
  private LocalDateTime scheduledAt;
  private AppointmentStatus status;
  private AppointmentType type;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
