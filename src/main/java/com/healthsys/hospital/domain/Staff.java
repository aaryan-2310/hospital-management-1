package com.healthsys.hospital.domain;


import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "staffs")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Staff implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "staffs_seq")
  @SequenceGenerator(name = "staffs_seq", sequenceName = "staffs_id_seq", allocationSize = 50)
  private Long id;

  // <SPEC_FORGE:ENTITY:Staff:GENERATED:V1:START>
  @Column(name = "active", nullable = false)
  private Boolean active;

  @Column(name = "email", nullable = false, unique = true)
  private String email;

  @Column(name = "employee_id", nullable = false, unique = true)
  private String employeeId;

  @Column(name = "first_name", nullable = false)
  private String firstName;

  @Column(name = "last_name", nullable = false)
  private String lastName;

  @Column(name = "license_number", unique = true)
  private String licenseNumber;

  @Column(name = "phone", nullable = false)
  private String phone;

  @Column(name = "role", nullable = false)
  private StaffRole role;

  @Column(name = "specialisation")
  private String specialisation;

  @Column(name = "deleted", nullable = false)
  @Builder.Default
  private boolean deleted = false;

  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @Column(name = "updated_at", nullable = false)
  private LocalDateTime updatedAt;
  // <SPEC_FORGE:ENTITY:Staff:GENERATED:V1:END>
}
