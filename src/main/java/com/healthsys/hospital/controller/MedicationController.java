package com.healthsys.hospital.controller;

import com.healthsys.hospital.dto.MedicationDto;
import com.healthsys.hospital.service.MedicationService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@RestController
@RequestMapping("/api/medications")
@RequiredArgsConstructor
@Tag(name = "Medication", description = "Medication CRUD operations")
public class MedicationController {

  private final MedicationService service;

  // <SPEC_FORGE:CONTROLLER:Medication:GENERATED:V1:START>
  @GetMapping
  @Operation(summary = "List all Medication records")
  public Page<MedicationDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find Medication by ID")
  public ResponseEntity<MedicationDto> findById(@PathVariable Long id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new Medication")
  public ResponseEntity<MedicationDto> create(@RequestBody MedicationDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/medications/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update Medication by ID")
  public ResponseEntity<MedicationDto> update(
      @PathVariable Long id, @RequestBody MedicationDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete Medication by ID")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
  // <SPEC_FORGE:CONTROLLER:Medication:GENERATED:V1:END>
}
