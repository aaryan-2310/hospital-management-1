package com.healthsys.hospital.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "prescriptions")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Prescription implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "prescriptions_seq")
  @SequenceGenerator(name = "prescriptions_seq", sequenceName = "prescriptions_id_seq", allocationSize = 50)
  private Long id;

  // <SPEC_FORGE:ENTITY:Prescription:GENERATED:V1:START>
  @Column(name = "issued_at", nullable = false)
  private LocalDateTime issuedAt;

  @Column(name = "notes")
  private String notes;

  @Column(name = "prescription_number", nullable = false, unique = true)
  private String prescriptionNumber;

  @Column(name = "status", nullable = false)
  private PrescriptionStatus status;

  @Column(name = "valid_until", nullable = false)
  private LocalDate validUntil;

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
  // <SPEC_FORGE:ENTITY:Prescription:GENERATED:V1:END>
}
