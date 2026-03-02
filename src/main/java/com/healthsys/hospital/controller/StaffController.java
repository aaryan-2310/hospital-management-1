package com.healthsys.hospital.controller;

import com.healthsys.hospital.dto.StaffDto;
import com.healthsys.hospital.service.StaffService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@RestController
@RequestMapping("/api/staffs")
@RequiredArgsConstructor
@Tag(name = "Staff", description = "Staff CRUD operations")
public class StaffController {

  private final StaffService service;

  // <SPEC_FORGE:CONTROLLER:Staff:GENERATED:V1:START>
  @GetMapping
  @Operation(summary = "List all Staff records")
  public Page<StaffDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find Staff by ID")
  public ResponseEntity<StaffDto> findById(@PathVariable Long id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new Staff")
  public ResponseEntity<StaffDto> create(@RequestBody StaffDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/staffs/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update Staff by ID")
  public ResponseEntity<StaffDto> update(
      @PathVariable Long id, @RequestBody StaffDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete Staff by ID")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
  // <SPEC_FORGE:CONTROLLER:Staff:GENERATED:V1:END>
}
