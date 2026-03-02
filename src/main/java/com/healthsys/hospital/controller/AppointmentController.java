package com.healthsys.hospital.controller;

import com.healthsys.hospital.dto.AppointmentDto;
import com.healthsys.hospital.service.AppointmentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
@Tag(name = "Appointment", description = "Appointment CRUD operations")
public class AppointmentController {

  private final AppointmentService service;

  // <SPEC_FORGE:CONTROLLER:Appointment:GENERATED:V1:START>
  @GetMapping
  @Operation(summary = "List all Appointment records")
  public Page<AppointmentDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find Appointment by ID")
  public ResponseEntity<AppointmentDto> findById(@PathVariable Long id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new Appointment")
  public ResponseEntity<AppointmentDto> create(@RequestBody AppointmentDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/appointments/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update Appointment by ID")
  public ResponseEntity<AppointmentDto> update(
      @PathVariable Long id, @RequestBody AppointmentDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete Appointment by ID")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
  // <SPEC_FORGE:CONTROLLER:Appointment:GENERATED:V1:END>
}
