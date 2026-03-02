package com.healthsys.hospital.domain;


import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "departments")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Department implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "departments_seq")
  @SequenceGenerator(name = "departments_seq", sequenceName = "departments_id_seq", allocationSize = 50)
  private Long id;

  // <SPEC_FORGE:ENTITY:Department:GENERATED:V1:START>
  @Column(name = "active", nullable = false)
  private Boolean active;

  @Column(name = "capacity")
  private Integer capacity;

  @Column(name = "code", nullable = false, unique = true)
  private String code;

  @Column(name = "floor")
  private Integer floor;

  @Column(name = "name", nullable = false, unique = true)
  private String name;

  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @Column(name = "updated_at", nullable = false)
  private LocalDateTime updatedAt;
  // <SPEC_FORGE:ENTITY:Department:GENERATED:V1:END>
}
