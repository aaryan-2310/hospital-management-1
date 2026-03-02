package com.healthsys.hospital.domain;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "patients")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Patient implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "patients_seq")
  @SequenceGenerator(name = "patients_seq", sequenceName = "patients_id_seq", allocationSize = 50)
  private Long id;

  // <SPEC_FORGE:ENTITY:Patient:GENERATED:V1:START>
  @Column(name = "active", nullable = false)
  private Boolean active;

  @Column(name = "allergies")
  private String allergies;

  @Column(name = "blood_group")
  private PatientBloodGroup bloodGroup;

  @Column(name = "date_of_birth", nullable = false)
  private LocalDate dateOfBirth;

  @Column(name = "email", unique = true)
  private String email;

  @Column(name = "first_name", nullable = false)
  private String firstName;

  @Column(name = "gender", nullable = false)
  private PatientGender gender;

  @Column(name = "last_name", nullable = false)
  private String lastName;

  @Column(name = "mrn", nullable = false, unique = true)
  private String mrn;

  @Column(name = "phone", nullable = false)
  private String phone;

  @Column(name = "deleted", nullable = false)
  @Builder.Default
  private boolean deleted = false;

  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @Column(name = "updated_at", nullable = false)
  private LocalDateTime updatedAt;
  // <SPEC_FORGE:ENTITY:Patient:GENERATED:V1:END>
}
