package com.healthsys.hospital.controller;

import com.healthsys.hospital.dto.PrescriptionItemDto;
import com.healthsys.hospital.service.PrescriptionItemService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@RestController
@RequestMapping("/api/prescription-items")
@RequiredArgsConstructor
@Tag(name = "PrescriptionItem", description = "PrescriptionItem CRUD operations")
public class PrescriptionItemController {

  private final PrescriptionItemService service;

  // <SPEC_FORGE:CONTROLLER:PrescriptionItem:GENERATED:V1:START>
  @GetMapping
  @Operation(summary = "List all PrescriptionItem records")
  public Page<PrescriptionItemDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find PrescriptionItem by ID")
  public ResponseEntity<PrescriptionItemDto> findById(@PathVariable Long id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new PrescriptionItem")
  public ResponseEntity<PrescriptionItemDto> create(@RequestBody PrescriptionItemDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/prescription-items/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update PrescriptionItem by ID")
  public ResponseEntity<PrescriptionItemDto> update(
      @PathVariable Long id, @RequestBody PrescriptionItemDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete PrescriptionItem by ID")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
  // <SPEC_FORGE:CONTROLLER:PrescriptionItem:GENERATED:V1:END>
}
