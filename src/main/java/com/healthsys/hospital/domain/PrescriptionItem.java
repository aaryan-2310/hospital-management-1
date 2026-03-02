package com.healthsys.hospital.domain;


import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "prescription_items")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionItem implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "prescription_items_seq")
  @SequenceGenerator(name = "prescription_items_seq", sequenceName = "prescription_items_id_seq", allocationSize = 50)
  private Long id;

  // <SPEC_FORGE:ENTITY:PrescriptionItem:GENERATED:V1:START>
  @Column(name = "dosage", nullable = false)
  private String dosage;

  @Column(name = "duration_days", nullable = false)
  private Integer durationDays;

  @Column(name = "frequency", nullable = false)
  private String frequency;

  @Column(name = "instructions")
  private String instructions;

  @Column(name = "quantity", nullable = false)
  private Integer quantity;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "medication_id")
  private Medication medication;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "prescription_id")
  private Prescription prescription;

  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @Column(name = "updated_at", nullable = false)
  private LocalDateTime updatedAt;
  // <SPEC_FORGE:ENTITY:PrescriptionItem:GENERATED:V1:END>
}
