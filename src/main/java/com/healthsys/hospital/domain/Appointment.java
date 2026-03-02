package com.healthsys.hospital.domain;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "appointments")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Appointment implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "appointments_seq")
  @SequenceGenerator(name = "appointments_seq", sequenceName = "appointments_id_seq", allocationSize = 50)
  private Long id;

  // <SPEC_FORGE:ENTITY:Appointment:GENERATED:V1:START>
  @Column(name = "cancel_reason")
  private String cancelReason;

  @Column(name = "diagnosis")
  private String diagnosis;

  @Column(name = "duration_mins", nullable = false)
  private Integer durationMins;

  @Column(name = "notes")
  private String notes;

  @Column(name = "scheduled_at", nullable = false)
  private LocalDateTime scheduledAt;

  @Column(name = "status", nullable = false)
  private AppointmentStatus status;

  @Column(name = "type", nullable = false)
  private AppointmentType type;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "department_id")
  private Department department;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "patient_id")
  private Patient patient;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "staff_id")
  private Staff staff;

  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @Column(name = "updated_at", nullable = false)
  private LocalDateTime updatedAt;
  // <SPEC_FORGE:ENTITY:Appointment:GENERATED:V1:END>
}
