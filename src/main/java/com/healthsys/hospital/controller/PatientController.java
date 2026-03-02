package com.healthsys.hospital.controller;

import com.healthsys.hospital.dto.PatientDto;
import com.healthsys.hospital.service.PatientService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
@Tag(name = "Patient", description = "Patient CRUD operations")
public class PatientController {

  private final PatientService service;

  // <SPEC_FORGE:CONTROLLER:Patient:GENERATED:V1:START>
  @GetMapping
  @Operation(summary = "List all Patient records")
  public Page<PatientDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find Patient by ID")
  public ResponseEntity<PatientDto> findById(@PathVariable Long id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new Patient")
  public ResponseEntity<PatientDto> create(@RequestBody PatientDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/patients/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update Patient by ID")
  public ResponseEntity<PatientDto> update(
      @PathVariable Long id, @RequestBody PatientDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete Patient by ID")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
  // <SPEC_FORGE:CONTROLLER:Patient:GENERATED:V1:END>
}
