package com.healthsys.hospital.controller;

import com.healthsys.hospital.dto.PrescriptionDto;
import com.healthsys.hospital.service.PrescriptionService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@RestController
@RequestMapping("/api/prescriptions")
@RequiredArgsConstructor
@Tag(name = "Prescription", description = "Prescription CRUD operations")
public class PrescriptionController {

  private final PrescriptionService service;

  // <SPEC_FORGE:CONTROLLER:Prescription:GENERATED:V1:START>
  @GetMapping
  @Operation(summary = "List all Prescription records")
  public Page<PrescriptionDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find Prescription by ID")
  public ResponseEntity<PrescriptionDto> findById(@PathVariable Long id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new Prescription")
  public ResponseEntity<PrescriptionDto> create(@RequestBody PrescriptionDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/prescriptions/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update Prescription by ID")
  public ResponseEntity<PrescriptionDto> update(
      @PathVariable Long id, @RequestBody PrescriptionDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete Prescription by ID")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
  // <SPEC_FORGE:CONTROLLER:Prescription:GENERATED:V1:END>
}
