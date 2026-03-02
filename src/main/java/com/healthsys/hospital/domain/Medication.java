package com.healthsys.hospital.domain;


import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "medications")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Medication implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "medications_seq")
  @SequenceGenerator(name = "medications_seq", sequenceName = "medications_id_seq", allocationSize = 50)
  private Long id;

  // <SPEC_FORGE:ENTITY:Medication:GENERATED:V1:START>
  @Column(name = "active", nullable = false)
  private Boolean active;

  @Column(name = "category", nullable = false)
  private String category;

  @Column(name = "generic_name")
  private String genericName;

  @Column(name = "name", nullable = false)
  private String name;

  @Column(name = "reorder_level", nullable = false)
  private Integer reorderLevel;

  @Column(name = "stock_level", nullable = false)
  private Integer stockLevel;

  @Column(name = "unit", nullable = false)
  private MedicationUnit unit;

  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @Column(name = "updated_at", nullable = false)
  private LocalDateTime updatedAt;
  // <SPEC_FORGE:ENTITY:Medication:GENERATED:V1:END>
}
